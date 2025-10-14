import os
from pathlib import Path
from dotenv import load_dotenv

RACINE = Path(__file__).resolve().parents[1]
load_dotenv(RACINE / ".env")

PG_HOST = os.getenv("PG_HOST", "localhost")
PG_PORT = int(os.getenv("PG_PORT", "5432"))
PG_BASE = os.getenv("PG_BASE", "meteo_db")
PG_UTIL = os.getenv("PG_UTIL", "postgres")
PG_MDP  = os.getenv("PG_MDP", "yunes")

ID_DATASET = os.getenv("ID_DATASET", "6569b3d7d193b4daf2b43edc")
PERIODES_VOULEES = [p.strip() for p in os.getenv("PERIODES_VOULEES", "1950-2023,2024-2025").split(",")]

DOSSIER_DONNEES = RACINE / "donnees"
DOSSIER_MANIFESTES = DOSSIER_DONNEES / "manifestes"
DOSSIER_BRUTES = DOSSIER_DONNEES / "brutes"
DOSSIER_INTER = DOSSIER_DONNEES / "intermediaires"
DOSSIER_JOURNAUX = RACINE / "journaux"
DOSSIER_JOURNAUX.mkdir(parents=True, exist_ok=True)

URL_DATASET_API = f"https://www.data.gouv.fr/api/1/datasets/{ID_DATASET}/"

def url_connexion_sqlalchemy():
    return f"postgresql+psycopg://{PG_UTIL}:{PG_MDP}@{PG_HOST}:{PG_PORT}/{PG_BASE}"
