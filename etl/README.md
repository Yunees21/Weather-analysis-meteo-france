les scripts font l’Extraction, la Transformation et le Chargement des données météo mensuelles (Météo-France, open data) dans PostgreSQL, adaptées au schéma BD

//POUR TRAVAILLER SUR LES CONTAINERS DOCKER (SIMPLE ET RAPIDE)

Prérequis:
 -docker
 -docker compose

Installation:
 -cloner le projet

Utilisation:
 -cd etl
 -pip install -r requirement.txt
 -python scripts/tester_connexion.py
 -python scripts/obtenir_manifeste.py
 -head -n 51 donnees/manifestes/manifeste.csv > donnees/manifestes/tmp.csv && mv donnees/manifestes/tmp.csv donnees/manifestes/manifeste.csv //pour recup par exemple 51 departement
 -python scripts/telecharger_et_concatener.py
 -python scripts/nettoyer_parquet.py
 -python scripts/charger_postgres_schema_equipe.py [max de ligne que vous voulez recup(observation)] 



//POUR TRAVAILLER SUR VOTRE MACHINE


Prérequis:

- Python 3.10+
- PostgreSQL 13+ (service actif)
- Accès Internet (pour télécharger les fichiers open data)
- `pip` / `venv`

Installation:


git clone <ton_git>/etl-meteo.git
cd etl-meteo
python -m venv .venv
source .venv/bin/activate        
pip install -r requirements.txt
cp .env.example .env


