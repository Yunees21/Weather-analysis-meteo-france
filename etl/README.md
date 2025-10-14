
les scripts font l’Extraction, la Transformation et le Chargement des données météo mensuelles (Météo-France, open data) dans PostgreSQL, adaptées au schéma BD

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
