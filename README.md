# Évaluation Microservices — Persistance Hibernate / JPA

Ce dépôt regroupe les 3 exercices de l'évaluation (`evaluation-micro`) :
- `exercice1-gestion-stock` : Gestion de stock (`Categorie`, `Produit`, `Commande`, `LigneCommandeProduit`, requête nommée `> 100 DH`, affichage commande)
- `exercice2-gestion-projets` : Gestion de projets (`Employe`, `Projet`, `Tache`, `EmployeTache`, requête nommée `> 1000 DH`, tâches réalisées avec dates réelles)
- `exercice3-gestion-etat-civil` : Gestion de l'état civil (`Personne`, `Homme`, `Femme`, `Mariage`, requête native nommée, requête nommée `>= 2 mariages`, API Criteria pour 4 épouses, affichage détaillé)

## Exécution des tests
```bash
./mvnw test
```

## Capture d'écran d'exécution

Commande exécutée : `.\mvnw.cmd test`

![Capture d'exécution - evaluation-micro](screenshots/execution.png)
