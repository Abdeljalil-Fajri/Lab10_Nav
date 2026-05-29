# StudentHub

## Description du projet
StudentHub est une application Android développée en Java simulant un tableau de bord étudiant. Elle permet à l'utilisateur de naviguer entre trois écrans distincts via un menu latéral de type Navigation Drawer : un écran d'accueil affichant les informations de l'étudiant et ses échéances, un écran de notes avec des barres de progression par matière, et un écran listant les cours inscrits. L'application illustre la navigation modulaire sous Android en combinant une activité unique avec plusieurs fragments échangés dynamiquement.

---

## Structure du projet
Le projet est contenu dans le package `com.example.navigationdrawerdemo` et organisé selon les responsabilités suivantes :

* **`MainActivity.java`** : activité principale qui gère le Navigation Drawer, la Toolbar, et les transactions de fragments.
* **`HomeFragment.java`** : fragment affichant le tableau de bord de l'étudiant.
* **`GradesFragment.java`** : fragment affichant les notes par matière avec des barres de progression.
* **`CoursesFragment.java`** : fragment de type `ListFragment` affichant la liste des cours inscrits.

---

## Fonctionnalités

### Navigation Drawer
Un menu latéral s'ouvre par glissement depuis le bord gauche de l'écran ou via le bouton hamburger dans la Toolbar. Il contient trois éléments de navigation associés chacun à une icône vectorielle. Un en-tête personnalisé affiche le nom de l'étudiant, son identifiant et sa filière. La sélection d'un élément ferme automatiquement le tiroir via `closeDrawer()` et affiche un message Toast confirmant la navigation.

### Écran d'accueil
Le fragment d'accueil présente trois cartes `MaterialCardView`. La première carte affiche un message de bienvenue personnalisé avec le nom de l'étudiant et un rappel des travaux à rendre. La deuxième carte affiche trois statistiques rapides : le nombre de cours, la moyenne générale et le nombre de travaux à rendre prochainement. La troisième carte liste les prochaines échéances avec leurs délais respectifs, codés par couleur selon leur urgence.

### Écran des notes
Le fragment des notes affiche une carte par matière, chacune contenant le nom de la matière, la note obtenue sur 20, et une barre de progression horizontale représentant visuellement le score. La couleur de la barre et de la note s'adapte selon le niveau : vert pour une bonne note, orange pour une note moyenne, et rouge pour une note insuffisante.

### Écran des cours
Le fragment des cours étend `ListFragment` et affiche la liste complète des matières enseignées au semestre. L'affichage repose sur un `ArrayAdapter` avec le layout système `simple_list_item_1` pour un rendu simple et lisible.

### Gestion du bouton retour
La méthode `onBackPressed()` est surchargée pour fermer le drawer s'il est ouvert avant de quitter l'application, évitant ainsi une fermeture brutale lors de la navigation.

---

## Architecture
L'application suit le principe d'une activité unique avec plusieurs fragments. `MainActivity` joue le rôle de conteneur principal et implémente l'interface `NavigationView.OnNavigationItemSelectedListener` pour intercepter les clics du menu latéral.

Les transactions de fragments sont gérées via `getSupportFragmentManager().beginTransaction().replace().commit()`, ce qui remplace le fragment actif dans le `FrameLayout` identifié par `fragment_container` sans empiler les écrans dans la back stack.

Le `ActionBarDrawerToggle` synchronise l'animation du bouton hamburger avec l'état ouvert ou fermé du drawer, et est attaché au `DrawerLayout` via `addDrawerListener()`.

---

## Composants principaux utilisés
* **DrawerLayout** : conteneur racine permettant le comportement du menu latéral.
* **NavigationView** : composant Material Design affichant le menu et l'en-tête du drawer.
* **Toolbar** : barre d'action personnalisée remplaçant l'ActionBar par défaut.
* **ActionBarDrawerToggle** : gère l'icône hamburger et l'animation d'ouverture du drawer.
* **FrameLayout** : conteneur dynamique qui reçoit les fragments.
* **FragmentManager** : gestionnaire de transactions entre fragments.
* **ListFragment** : fragment spécialisé affichant une liste via un adaptateur.
* **MaterialCardView** : cartes avec coins arrondis et élévation pour l'affichage des données.
* **ProgressBar** : barre de progression horizontale pour la visualisation des notes.

---

## Installation
1. Ouvrir le projet dans Android Studio.
2. Laisser Gradle synchroniser les dépendances automatiquement.
3. Lancer l'application sur un émulateur ou un appareil physique avec API 24 minimum.

---

## Technologies utilisées
* **Langage** : Java
* **Environnement** : Android Studio
* **SDK minimum** : API 24 (Android 7.0)
* **Composants principaux** : `DrawerLayout`, `NavigationView`, `FragmentManager`, `ListFragment`, `MaterialCardView`, `ProgressBar`, `ActionBarDrawerToggle`, `Toolbar`

# Video Demo:


https://github.com/user-attachments/assets/3fd9a942-0647-426a-af3f-1a3b558bcbec

