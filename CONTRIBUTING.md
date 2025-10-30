# Guide de contribution

Ce document établit les conventions et bonnes pratiques à suivre pour le projet.

## Table des matières

- [Convention de nommage des branches](#convention-de-nommage-des-branches)
- [Conventions Python](#conventions-python)
- [Conventions Java](#conventions-java)
- [Workflow Git](#workflow-git)


## Convention de nommage des branches

Les branches doivent suivre le format suivant :

```
<domaine>/<fonctionnalité>
```

### Exemple

- back-end
- front-end
- devops
- qualite
- etl
- bdd


### Exemples de branches

```
back-end/authentification-utilisateur
front-end/tableau-bord-admin
devops/pipeline-deploiement
etl/extraction-donnees-clients
bdd/migration-schema
```

### Règles de nommage des branches

- Utiliser uniquement des minuscules
- Séparer les mots par des tirets (`-`)
- Utiliser le français pour la fonctionnalité

## Conventions Python

Le code Python suit la [PEP 8](https://pep8.org/) avec des noms en **français**.

### Fichiers et modules

- Utiliser des minuscules avec des underscores (`snake_case`)
- Noms descriptifs et en français quand c'est en rapport avec les données sinon anglais


### Variables et fonctions

- Utiliser `snake_case` (minuscules avec underscores)
- Noms en  français quand c'est en rapport avec les données sinon anglais et explicites


### Classes

- Utiliser `PascalCase` (première lettre de chaque mot en majuscule)
- Noms en  français quand c'est en rapport avec les données sinon anglais et explicites


### Constantes

- Utiliser des MAJUSCULES avec underscores
- Noms en français quand c'est en rapport avec les données sinon anglais et explicites


### Exemple complet Python

```python
ROLE_ADMINISTRATEUR = "admin"
ROLE_UTILISATEUR = "user"

class Utilisateur:

    def __init__(self, nom: str, email: str, age: int):
        self.nom = nom
        self.email = email
        self.age = age
        self.mot_de_passe = None
    
def creer_nouvel_utilisateur(nom: str, email: str) -> Utilisateur:
    pass

def calculer_age_moyen(liste_utilisateurs: List[Utilisateur]) -> float:
    total_ages = sum(u.age for u in liste_utilisateurs)
    return total_ages / len(liste_utilisateurs)
```

## Conventions Java

Le code Java suit les conventions standard avec des noms en **français**.

### Fichiers et packages

- Nom de fichier = Nom de la classe (PascalCase)
- Packages en minuscules avec points

### Variables et méthodes

- Utiliser `camelCase` (première lettre en minuscule)
- Noms en  français quand c'est en rapport avec les données sinon anglais et explicites


### Classes et interfaces

- Utiliser `PascalCase`
- Noms en  français quand c'est en rapport avec les données sinon anglais et explicites
- Interfaces peuvent commencer par `I`


### Exemple complet Java

```java
package com.entreprise.gestion.utilisateurs;
import java.util.List;

public class ServiceUtilisateurs {
    
    public static final String ROLE_ADMINISTRATEUR = "admin";
    public static final String ROLE_UTILISATEUR = "user";
    private static final int LONGUEUR_MINIMALE_MOT_DE_PASSE = 8;

    private RepositoireUtilisateurs repositoire;
    private String configurationChemin;
    

    public ServiceUtilisateurs(RepositoireUtilisateurs repositoire) {
        this.repositoire = repositoire;
    }
    
    public Utilisateur creerUtilisateur(String nom, String email) {
        Utilisateur nouvelUtilisateur = new Utilisateur();
        nouvelUtilisateur.setNom(nom);
        nouvelUtilisateur.setEmail(email);
        return repositoire.sauvegarder(nouvelUtilisateur);
    }
    
    private boolean verifierMotDePasse(String motDePasse) {
        return motDePasse != null && 
               motDePasse.length() >= LONGUEUR_MINIMALE_MOT_DE_PASSE;
    }

    public double calculerAgeMoyen(List<Utilisateur> listeUtilisateurs) {
        return listeUtilisateurs.stream()
            .mapToInt(Utilisateur::getAge)
            .average()
            .orElse(0.0);
    }
}
```

## Workflow Git

### Commits

- Messages de commit en français
- Format : `<type>(<composant>): <description courte>`

Types de commits :
- `feat(composant)` : Nouvelle fonctionnalité
- `fix(composant)` : Correction de bug
- `docs(composant)` : Documentation
- `style(composant)` : Formatage, ponctuation
- `refactor(composant)` : Refactorisation du code
- `test(composant)` : Ajout ou modification de tests
- `chore(composant)` : Tâches de maintenance

Exemples :
```
feat(user): ajout de l'authentification par email
fix(tva): correction du calcul de la TVA
docs(infra): mise à jour du guide d'installation
refactor(user): optimisation de la requête utilisateurs
test(commande): ajout des tests pour le service commandes
```

