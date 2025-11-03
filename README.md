# Météo Sphère

Application de visualisation des données météorologiques et climatiques de Météo France

## Services


## Prérequis

- Docker
- Docker Compose 

## Lancement de l'application
1. **Cloner le projet**
```bash
    git clone git@gitlabvigan.iem:m1projettutore2025-2026-groupe2/meteo-sphere.git
    cd meteo-sphere
```

2. **Construire les conteneurs des services**
```bash
    docker-compose up -d --build
```

3. **Vérifier que les services sont démarrés**
```bash
   docker-compose ps
```


### Commandes Docker utiles

```bash
# Arrêter tous les services
docker-compose down

# Voir les logs d'un service spécifique
docker-compose logs -f <service>

# Redémarrer un service
docker-compose restart <service>

# Rebuild et relancer après des modifications
docker-compose up -d --build
```

### Wiki
- [Accéder au wiki GitLab](https://gitlabvigan.iem/m1projettutore2025-2026-groupe2/meteo-sphere/-/wikis/home)
