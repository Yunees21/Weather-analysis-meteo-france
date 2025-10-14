from pathlib import Path
import sys
RACINE = Path(__file__).resolve().parents[1]
sys.path.insert(0, str(RACINE))
import datetime as dt
import pandas as pd
from sqlalchemy import create_engine, text
from config.config import url_connexion_sqlalchemy, DOSSIER_INTER, DOSSIER_JOURNAUX
from scripts.outils import init_logger


LOG = init_logger(DOSSIER_JOURNAUX / "etl.log")

def upsert_stations(conn, dfdim):
    req = text("""
        INSERT INTO station (num_poste, nom_station, latitude, longitude, altitude, id_departement)
        SELECT :num_poste, :nom_station, :latitude, :longitude, :altitude, d.id_departement
        FROM departement d
        WHERE d.code_departement = :code_dep
        ON CONFLICT (num_poste) DO UPDATE SET
            nom_station = EXCLUDED.nom_station,
            latitude = EXCLUDED.latitude,
            longitude = EXCLUDED.longitude,
            altitude = EXCLUDED.altitude
        ;
    """)
    nb=0
    for _, r in dfdim.iterrows():
        params = dict(
            num_poste = int(r["station_id"]),
            nom_station = str(r.get("station_nom") or ""),
            latitude = float(r["lat"]) if pd.notna(r["lat"]) else None,
            longitude = float(r["lon"]) if pd.notna(r["lon"]) else None,
            altitude = float(r["altitude_m"]) if pd.notna(r["altitude_m"]) else None,
            code_dep = str(r["dep"]),
        )
        conn.execute(req, params)
        nb += 1
    return nb

def upsert_periodes(conn, dfdim):

    req = text("""
        INSERT INTO periode (annee, mois, date_debut, date_fin)
        VALUES (:annee, :mois, :date_debut, :date_fin)
        ON CONFLICT (annee, mois) DO NOTHING;
    """)
    nb=0
    for _, r in dfdim.iterrows():
        if pd.isna(r["annee"]) or pd.isna(r["mois"]):
            continue
        an = int(r["annee"]); mo = int(r["mois"])
        date_debut = dt.date(an, mo, 1)
        if mo==12:
            date_fin = dt.date(an, 12, 31)
        else:
            date_fin = dt.date(an + (mo//12), (mo%12)+1, 1) - dt.timedelta(days=1)
        conn.execute(req, dict(annee=an, mois=mo, date_debut=date_debut, date_fin=date_fin))
        nb+=1
    return nb

def inserer_observations(conn, dfobs):

    map_station = dict(conn.execute(text("SELECT num_poste, id_station FROM station")))
 
    map_periode = {(an,mo):pid for (an,mo,pid) in conn.execute(text("SELECT annee, mois, id_periode FROM periode"))}

    ins = text("""
        INSERT INTO observation (
          id_station, id_periode,
          temperature_moyenne, temperature_min, temperature_max,
          precipitation, qtm, qtn, qtx, qrr
        ) VALUES (
          :id_station, :id_periode,
          :tavg, :tmin, :tmax,
          :prcp, :qtm, :qtn, :qtx, :qrr
        )
        ON CONFLICT (id_station, id_periode) DO UPDATE SET
          temperature_moyenne = EXCLUDED.temperature_moyenne,
          temperature_min = EXCLUDED.temperature_min,
          temperature_max = EXCLUDED.temperature_max,
          precipitation = EXCLUDED.precipitation,
          qtm = EXCLUDED.qtm, qtn = EXCLUDED.qtn, qtx = EXCLUDED.qtx, qrr = EXCLUDED.qrr
        ;
    """)

    nb=0
    for _, r in dfobs.iterrows():
        keyp = (int(r["annee"]), int(r["mois"]))
        idp = map_periode.get(keyp)
        ids = map_station.get(int(r["station_id"]))
        if not idp or not ids:
            continue
        params = dict(
            id_station=ids, id_periode=idp,
            tavg=float(r["tavg_c"]) if pd.notna(r["tavg_c"]) else None,
            tmin=float(r["tmin_c"]) if pd.notna(r["tmin_c"]) else None,
            tmax=float(r["tmax_c"]) if pd.notna(r["tmax_c"]) else None,
            prcp=float(r["prcp_mm"]) if pd.notna(r["prcp_mm"]) else None,
            qtm=int(r["qtm"]) if pd.notna(r["qtm"]) else None,
            qtn=int(r["qtn"]) if pd.notna(r["qtn"]) else None,
            qtx=int(r["qtx"]) if pd.notna(r["qtx"]) else None,
            qrr=int(r["qrr"]) if pd.notna(r["qrr"]) else None,
        )
        conn.execute(ins, params)
        nb+=1
    return nb

def log_etl(conn, statut: str, nb_lignes: int, details: str):
    req = text("""
        INSERT INTO log_etl (date_log, source, statut, nombre_lignes, details)
        VALUES (NOW(), 'data.gouv.fr – Météo-France', :statut, :nb, :details);
    """)
    conn.execute(req, dict(statut=statut, nb=nb_lignes, details=details))

def main():
    cible = DOSSIER_INTER / "mensuelles_france_propres.parquet"
    LOG.info(f"Lecture parquet propre: {cible}")
    df = pd.read_parquet(cible)

    
    df_station = df[["station_id","station_nom","lat","lon","altitude_m","dep"]].drop_duplicates()
    df_periode = df[["annee","mois","date"]].drop_duplicates()
   
    df_obs = df[[
        "station_id","annee","mois","tavg_c","tmin_c","tmax_c","prcp_mm","qtm","qtn","qtx","qrr"
    ]].copy()

    engine = create_engine(url_connexion_sqlalchemy(), future=True)

    total = 0
    with engine.begin() as conn:
        LOG.info("UPSERT stations…")
        nsta = upsert_stations(conn, df_station)
        LOG.info(f"Stations traitées: {nsta}")
        LOG.info("UPSERT périodes…")
        nper = upsert_periodes(conn, df_periode)
        LOG.info(f"Périodes traitées: {nper}")
        LOG.info("Insertion observations… (peut prendre du temps)")
        nobs = inserer_observations(conn, df_obs)
        total = nobs
        LOG.info(f"Observations insérées/mises à jour: {nobs}")
        log_etl(conn, "SUCCES", total, f"{nsta} stations, {nper} périodes, {nobs} observations")

    LOG.info("Chargement terminé.")

if __name__ == "__main__":
    main()
