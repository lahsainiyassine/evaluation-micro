# Évaluation Microservices — Persistance Hibernate / JPA

Ce dépôt regroupe les 3 exercices de l'évaluation (`evaluation-micro`) :
- `exercice1-gestion-stock` : Gestion de stock (`Categorie`, `Produit`, `Commande`, `LigneCommandeProduit`, requête nommée `> 100 DH`, affichage commande)
- `exercice2-gestion-projets` : Gestion de projets (`Employe`, `Projet`, `Tache`, `EmployeTache`, requête nommée `> 1000 DH`, tâches réalisées avec dates réelles)
- `exercice3-gestion-etat-civil` : Gestion de l'état civil (`Personne`, `Homme`, `Femme`, `Mariage`, requête native nommée, requête nommée `>= 2 mariages`, API Criteria pour 4 épouses, affichage détaillé)

## Exécution des tests
```bash
./mvnw test
```


## Captures d'écran d'exécution

### 1. Exercice 1 : Gestion de Stock (Commande, Produits, Dates)
![Exercice 1 : Gestion de Stock (Commande, Produits, Dates)](screenshots/01-exercice1-gestion-stock.png)

### 2. Exercice 2 : Gestion de Projets & Tâches
![Exercice 2 : Gestion de Projets & Tâches](screenshots/02-exercice2-gestion-projets.png)

### 3. Exercice 3 : Gestion d'État Civil
![Exercice 3 : Gestion d'État Civil](screenshots/03-exercice3-etat-civil.png)

### 4. Build multi-modules global (`mvnw test`)
![Build multi-modules global (`mvnw test`)](screenshots/04-reactor-maven-global.png)
