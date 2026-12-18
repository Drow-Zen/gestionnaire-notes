# Gestionnaire de notes

## Contexte
Projet du TP CN3 : utiliser Git et GitHub pour suivre le développement d'un petit programme.

## Objectifs
Gérer les notes d'une classe en console et garder l'historique du projet par étapes, avec un commit par étape.

## Fonctionnalités
- Ajouter un élève (nom vide ou doublon refusé) et lui ajouter des notes sur 20 (12,5 ou 12.5 accepté)
- Afficher chaque élève avec ses notes et sa moyenne
- Statistiques : moyenne de la classe, meilleur élève, classement
- Sauvegarder dans `notes.csv` et recharger (une ligne par élève, ex. `Alice;15.0;17.5`)

## Fonctionnement
`Eleve.java` stocke un élève et calcule sa moyenne. `GestionnaireNotes.java` gère la liste des élèves, les statistiques et le fichier. `Main.java` affiche le menu (choix 1 à 6, 0 pour quitter) et appelle les bonnes méthodes.

## Lancer le programme
```
cd src
javac *.java
java Main
```

**Technologies :** Java 17, Git, GitHub, VS Code.
