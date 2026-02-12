# Projet "Île Interdite"

## Description du projet

Le projet "Île Interdite" a été développé dans le cadre du projet de l'UE POGL en L2 Informatique à l'Université Paris-Saclay. Ce jeu coopératif simule une aventure où les joueurs doivent récupérer les quatre artefacts de l'île avant que celle-ci ne soit engloutie. Le jeu se joue de 2 à 4 joueurs, chacun ayant un rôle spécifique avec des capacités uniques. Les joueurs doivent collaborer pour sauver l'île et éviter sa submersion totale.

### Règles principales :
- Choisir un nombre de joueurs (de 2 à 4).
- Donner des noms aux joueurs et choisir leur rôle.
- À chaque tour, le joueur peut effectuer 3 actions parmi :
  - Se déplacer sur une tuile adjacente.
  - Assécher une tuile adjacente ou la sienne.
  - Donner une clé à un autre joueur sur la même tuile.
- Après les 3 actions, 0, 1 ou 2 clés sont tirés et donné au joueur et 3 cartes inondations sont tirés ce qui fait monter le niveau d'eau des tuiles correspondante.
- Si l'héliport est submergé ou si deux tuiles d'artefacts disparaissent avant leur récupération, la partie est perdue.
- Si un joueur se trouve sur une tuile qui a été submergé alors il est automatique déplacé sur une tuile adjacentes non submergé. Sinon il se noie et la partie est perdu.
- Si les 4 artefacts sont récupéré, qu'un joueur a une clé hélicoptere et que tout les joueurs sont sur l'héliport donc la partie est gagné.
- Les joueurs peuvent avoir jusqu'à 5 clés maximum et peuvent les supprimer ou les donner.
- Les joueurs peuvent utiliser des clés spéciales comme la clé "hélicoptère" pour s'envoler vers n'importe quel tuile et la clé "sac de sable" pour assecher n'importe quel tuile inondée pour des actions spéciales qui compte pas dans les 3 actions.

### Rôles des joueurs :
- **Pilote** : peut s'envoler 1 fois par tour sur n'importe quel tuile non submergé pour 1 action.
- **Explorateur** : peut se déplacer et assécher en diagonale pour 1 action.
- **Messager** : peut donner une clé à n'importe quel joueur, n'importe où pour 1 action.
- **Ingénieur** : peut assécher 2 tuiles pour 1 actions.
- **Plongeur** : peut se deplacer à travers plusieurs tuile submergé et arriver sur une tuile pour 1 action.
- **Navigateur** : peut déplacer n'importe quel joueur de 1 ou 2 tuiles adjacentes pour 1 action.

## Architecture du projet

Le projet a été développé en suivant l'architecture **MVC** (Modèle-Vue-Contrôleur), avec les éléments suivants :
- **Modèle** : Gère la logique du jeu (jeu, pioche, tuile, etc.).
- **Vue** : Interface utilisateur (affichage du jeu, des joueurs, etc.).
- **Contrôleur** : Gère l'interaction entre la vue et le modèle (logique des actions des joueurs, etc.).

### Normes

- **Langage** : Java version 8 minimum
- **Affichage Graphique** : Swing
- **Convention** : camelCase

### Structure des dossiers

- **`/src`** : Dossier principal contenant tout le code source du projet.
  - **`/audio`** : Contient toutes les classes gérant l'audio du jeu.
  - **`/pattern`** : Contient les patterns **Observer** et **Observable**.
  - **`/modele`** : Contient les classes du modèles.
  - **`/controleur`** : Contient les classes du contrôleur.
  - **`/vue`** : Contient les classes qui gèrent l'affichage graphique de l'interface du jeu.
  - **`Main.java`** : Le point d'entrée du programme, qui démarre le jeu.

- **`/assets`** : Dossier contenant les ressources statiques du jeu, telles que les images (cartes, tuiles, personnages, etc.) et les fichiers audio.

- **`/tests`** : Contient les tests unitaires.

- **`/doc`** : Contient le diagramme des classes, cahier des charges, javadoc.

- **`Makefile`** : utilisé pour automatiser les tâches de compilation, d'exécution et de test du projet.


### Détails de la répartition du travail
- **Adel Mokhtari** : Responsable des fichiers **vue**, **audio** et **contrôleur**.
- **Abdelrahmen Bentahar** : Responsable des fichiers **modèle** et **contrôleur**.
- **Tests** : Chaque membre a testé le travail de l'autre pour assurer la qualité du projet.


### Les choses qui n'ont pas pu être faites par manque de temps :

1. **Effets visuels** :  
   - Ajout  d'animation visuelle, par exemple un hélicoptère qui s'envole loin de l'île  à la fin du jeu.

2. **Effets sonores** :  
   - Intégrer des effets sonores, comme un bruit d'eau lorsqu'une tuile est submergée.

3. **Niveaux de difficulté** :  
   - Implémenter différents niveaux de difficulté, permettant au joueur de choisir entre des niveaux plus faciles ou plus difficiles, avec des règles et des paramètres distincts.


## Installation

1. Clonez le dépôt Git sur votre machine :
   ```bash
   git clone https://gitlab.dsi.universite-paris-saclay.fr/abdelrahmen.bentahar/ile-interdite.git
   ```
2. Accédez au répertoire du projet :
   ```bash
   cd ile-interdite
   ```

## Utilisation

- Pour lancer le jeu, utilisez la commande `make` dans le terminal.
- Pour compiler le projet, utilisez `make compile`.
- Pour exécuter le programme après la compilation, utilisez `make execute`.
- Pour nettoyer les fichiers `.class` générés, utilisez `make clean`.
- Pour envoyer les modifications sur Git, utilisez `make push`.
- Pour générer la documentation Javadoc, utilisez `make javadoc`.

## Documentation Javadoc

La documentation complète du projet est disponible sous forme de **Javadoc**. Vous pouvez la consulter en suivant les étapes ci-dessous :

1. La documentation Javadoc est générée dans le dossier `doc/javadoc/`.
2. Pour générer la documentation, il suffit d'exécuter la commande suivante :
    `make javadoc`

3. Une fois la documentation générée, vous pouvez la consulter en ouvrant le fichier `index.html` situé dans le dossier `doc/javadoc/` avec un navigateur web.

## Auteurs

- **Mokhtari Adel** étudiant en L2 Informatique Université Paris-Saclay, groupe 3.
- **Bentahar Abdelrahmen** étudiant en L2 Informatique Université Paris-Saclay, groupe 3.

Projet réalisé pour l'UE POGL.
