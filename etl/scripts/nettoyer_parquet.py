from pathlib import Path
import sys
RACINE = Path(__file__).resolve().parents[1]
sys.path.insert(0, str(RACINE))






import numpy as np
import pandas as pd
from config.config import DOSSIER_INTER, DOSSIER_JOURNAUX
from scripts.outils import init_logger


LOG = init_logger(DOSSIER_JOURNAUX / "etl.log")


RENOMS = {
    "NUM_POSTE": "station_id",
    "NOM_USUEL": "station_nom",
    "LAT": "lat",
    "LON": "lon",
    "ALTI": "altitude_m",
    "AAAAMM": "aaaamm",
    "TM": "tavg_c",
    "TN": "tmin_c",
    "TX": "tmax_c",
    "RR": "prcp_mm",
    "QTM": "qtm",
    "QTN": "qtn",
    "QTX": "qtx",
    "QRR": "qrr",
}

def main():
    src = DOSSIER_INTER / "mensuelles_france.parquet"
    dst = DOSSIER_INTER / "mensuelles_france_propres.parquet"
    LOG.info(f"Lecture: {src}")
    df = pd.read_parquet(src)

    df = df.rename(columns={k: v for k, v in RENOMS.items() if k in df.columns})


    if "aaaamm" in df.columns:
        df["annee"] = (df["aaaamm"].astype(str).str[:4]).astype("Int64")
        df["mois"] = (df["aaaamm"].astype(str).str[4:6]).astype("Int64")
        df["date"] = pd.to_datetime(
            df["annee"].astype(str) + "-" + df["mois"].astype(str) + "-01",
            errors="coerce"
        ).dt.date


    for c in ["lat","lon","altitude_m","tavg_c","tmin_c","tmax_c","prcp_mm"]:
        if c in df.columns:
            df[c] = pd.to_numeric(df[c], errors="coerce")
            df[c] = df[c].replace({np.inf: np.nan, -np.inf: np.nan})

    for c in ["qtm","qtn","qtx","qrr","annee","mois","station_id"]:
        if c in df.columns:
            df[c] = pd.to_numeric(df[c], errors="coerce").astype("Int64")

   
    colonnes = [c for c in [
        "station_id","station_nom","lat","lon","altitude_m","dep",
        "date","annee","mois","tavg_c","tmin_c","tmax_c","prcp_mm",
        "qtm","qtn","qtx","qrr","periode_fichier","__source_title"
    ] if c in df.columns]
    df = df[colonnes].drop_duplicates(subset=["station_id","date","dep"])

    LOG.info(f"Écriture: {dst} ({len(df)} lignes / {len(df.columns)} colonnes)")
    df.to_parquet(dst, index=False)

if __name__ == "__main__":
    main()
