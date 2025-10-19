# ETL Météo-Sphère

Pipeline d'**Extraction**, **Transformation** et **Chargement** (ETL) des données météorologiques mensuelles de Météo-France (Open Data) vers PostgreSQL pour le projet **Météo-Sphère**.

---

## 🐳 Méthode 1 : Utilisation avec Docker

### Prérequis
- Docker
- Docker Compose

### Installation
```bash
git clone git@gitlabvigan.iem:m1projettutore2025-2026-groupe2/meteo-sphere.git
cd meteo-sphere/etl
```

### Utilisation

1. **Installer les dépendances Python**
   ```bash
   pip install -r requirements.txt
   ```

2. **Tester la connexion à la base de données**
   ```bash
   python scripts/tester_connexion.py
   ```

3. **Récupérer le manifeste des données disponibles**
   ```bash
   python scripts/obtenir_manifeste.py
   ```

4. **Limiter le nombre de départements (optionnel)**

   Pour ne traiter que les 50 premiers départements par exemple :
   ```bash
   head -n 51 donnees/manifestes/manifeste.csv > donnees/manifestes/tmp.csv && \
   mv donnees/manifestes/tmp.csv donnees/manifestes/manifeste.csv
   ```

5. **Télécharger et concaténer les fichiers**
   ```bash
   python scripts/telecharger_et_concatener.py
   ```

6. **Nettoyer les fichiers Parquet**
   ```bash
   python scripts/nettoyer_parquet.py
   ```

7. **Charger les données dans PostgreSQL**
   ```bash
   python scripts/charger_postgres_schema_equipe.py [nombre_max_lignes]
   ```

   Remplacez `[nombre_max_lignes]` par le nombre maximum d'observations à charger (optionnel).

---

## Méthode 2 : Installation locale (Sans Docker)

### Prérequis
- Python 3.10+
- PostgreSQL 13+ (service actif)
- Accès Internet
- `pip` et `venv`

### Installation

1. **Cloner le projet**
   ```bash
   git clone git@gitlabvigan.iem:m1projettutore2025-2026-groupe2/meteo-sphere.git
   cd meteo-sphere/etl
   ```

2. **Créer un environnement virtuel**
   ```bash
   python -m venv .venv
   source .venv/bin/activate  # Linux/macOS
   # ou
   .venv\Scripts\activate     # Windows
   ```

3. **Installer les dépendances**
   ```bash
   pip install -r requirements.txt
   ```

4. **Configurer les variables d'environnement**
   ```bash
   cp .env.example .env
   ```

   Modifiez le fichier `.env` avec vos paramètres de connexion PostgreSQL.

---

## 📁 Structure de l'ETL

```
meteo-sphere/
└── etl/
    ├── scripts/
    │   ├── tester_connexion.py
    │   ├── obtenir_manifeste.py
    │   ├── telecharger_et_concatener.py
    │   ├── nettoyer_parquet.py
    │   └── charger_postgres_schema_equipe.py
    ├── donnees/
    │   └── manifestes/
    ├── requirements.txt
    ├── .env.example
    └── README.md
```

---
