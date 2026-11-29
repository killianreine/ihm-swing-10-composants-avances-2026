# IHM & Ergonomie

Codes sources utilisés dans les cours 10 à 14 d'IHM SWING : Composants avancés Swing.

## À propos

| | |
|---|---|
| **Matière** | IHM / Swing |
| **Cours** | n° 10 à 14 |
| **Thème** | Composants avancés |
| **Année universitaire** | 2026-2027 |
| **Langage** | Java |
| **Interface** | Swing |

## Objectif du projet

Ce dépôt présente le fonctionnement interne des composants avancés de Swing :

- la séparation entre modèle et vue (`ListModel`, `ComboBoxModel`) et les renderers ;
- `JTable` : modèle de table, renderers et éditeurs de cellules, tri et filtre ;
- `JTree` : nœuds, modèle d'arbre, sélection, ajout et suppression de nœuds ;
- les composants de saisie (`JSpinner`, `JSlider`, `JFormattedTextField`) et les sélecteurs (`JFileChooser`, `JColorChooser`) ;
- les barres d'outils, les menus contextuels et le partage d'actions avec `AbstractAction`.

Une partie bonus montre comment styliser les tableaux, les arbres et les listes.

## Structure du projet

Le projet Maven est contenu dans le dossier :

- `swing_10_composants_avances/`

Il contient plusieurs sous-packages Java correspondant aux exemples des cours :

### Cours 10 : les modèles de données

- `com.killianreine.modeles_partage`
  - un seul `DefaultComboBoxModel` affiché par une `JList` et une `JComboBox` ;
  - un `ListDataListener` qui compte les éléments.
- `com.killianreine.modeles_perso`
  - un modèle écrit à la main avec `AbstractListModel` (liste de tâches) ;
  - un `ListCellRenderer` simple.

### Cours 11 : `JTable` en profondeur

- `com.killianreine.table_modele`
  - une `JTable` branchée sur un `AbstractTableModel`.
- `com.killianreine.table_inventaire`
  - renderer de prix, éditeur à liste déroulante, tri et filtre avec `TableRowSorter`, ajout et suppression de lignes.

### Cours 12 : `JTree` en profondeur

- `com.killianreine.arbre_simple`
  - construction d'un arbre avec `DefaultMutableTreeNode` et `TreeSelectionListener`.
- `com.killianreine.arbre_explorateur`
  - mini-explorateur : ajouter, renommer et supprimer des nœuds avec `DefaultTreeModel`.

### Cours 13 : composants de saisie et sélecteurs

- `com.killianreine.saisie_formulaire`
  - `JSpinner` (nombre, date, liste), `JSlider`, `JFormattedTextField` (masque, nombre).
- `com.killianreine.selecteurs`
  - bloc-notes : ouvrir et enregistrer avec `JFileChooser`, couleur de fond avec `JColorChooser`.

### Cours 14 : barres d'outils et menus contextuels

- `com.killianreine.actions_editeur`
  - des `AbstractAction` partagées entre le menu, une `JToolBar` et un `JPopupMenu`.

### Bonus : styliser les composants avancés

- `com.killianreine.bonus_table_style` : lignes alternées, en-tête, pastilles de stock.
- `com.killianreine.bonus_arbre_icones` : icônes dessinées selon le type de fichier.
- `com.killianreine.bonus_liste_cartes` : une liste dont chaque ligne est une carte.

## Prérequis

- Java JDK 8 ou supérieur ;
- Maven ;
- un environnement de développement Java compatible (VS Code, IntelliJ IDEA, Eclipse, etc.).

## Utilisation

### 1. Compiler le projet

```bash
cd swing_10_composants_avances
mvn compile
```

### 2. Exécuter un exemple

```bash
cd swing_10_composants_avances
java -cp target/classes com.killianreine.table_inventaire.Main
```

Autres classes disponibles :

```bash
java -cp target/classes com.killianreine.modeles_partage.Main
java -cp target/classes com.killianreine.modeles_perso.Main
java -cp target/classes com.killianreine.table_modele.Main
java -cp target/classes com.killianreine.arbre_simple.Main
java -cp target/classes com.killianreine.arbre_explorateur.Main
java -cp target/classes com.killianreine.saisie_formulaire.Main
java -cp target/classes com.killianreine.selecteurs.Main
java -cp target/classes com.killianreine.actions_editeur.Main
java -cp target/classes com.killianreine.bonus_table_style.Main
java -cp target/classes com.killianreine.bonus_arbre_icones.Main
java -cp target/classes com.killianreine.bonus_liste_cartes.Main
```

## Points pédagogiques clés

- un composant avancé n'affiche pas des données qu'il contient : il affiche un **modèle** ;
- on modifie le modèle, jamais la vue : le modèle prévient les vues avec ses méthodes `fire...()` ;
- un renderer est un composant « tampon » réutilisé pour dessiner chaque cellule ;
- avec un tri ou un filtre, il faut convertir les indices de la vue vers le modèle ;
- une `Action` partagée garde le menu, la barre d'outils et le menu contextuel synchronisés.

---

Dépôt de [killianreine](https://github.com/killianreine) - Killian Reine.
