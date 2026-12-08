# Patron de structuration : Composite — Système de gestion de fichiers

## 1. Objectif du projet

Ce mini-projet illustre le patron de conception structurel **Composite** à travers un système de gestion de fichiers composé de dossiers et de fichiers (`TXT` et `PDF`). L'objectif est de manipuler uniformément un élément simple et un dossier (pouvant contenir des fichiers et d'autres sous-dossiers) via une interface commune `ComponentSF`.

---

## 2. Problématique résolue

* Un **dossier** peut contenir des fichiers (`TXT`, `PDF`) ainsi que d'autres **sous-dossiers** imbriqués sur plusieurs niveaux.
* Sans le patron **Composite**, le programme client devrait distinguer par des conditions (`if` / `instanceof`) un fichier d'un dossier, ce qui crée du couplage fort et alourdit la logique récursive.
* Avec **Composite**, tous les éléments partagent le type `ComponentSF` : appeler `decrire()` sur un fichier ou sur un dossier complet suit le même contrat, tandis que `Dossier` délègue l'affichage à chacun de ses éléments.

---

## 3. Participants et structure des fichiers

* `ComponentSF.java` : interface *Component* définissant les opérations communes (`decrire`, `ajouter`, `supprimer`, `obtenir`).
* `Fichier.java` : sous-interface étendant `ComponentSF` pour typer les fichiers.
* `TXT.java` : *Leaf* représentant un fichier texte (`type = "txt"`).
* `PDF.java` : *Leaf* représentant un fichier PDF (`type = "pdf"`).
* `Dossier.java` : *Composite* représentant un répertoire (`type = "dossier"`) contenant une liste de `ComponentSF` et propageant `decrire()` à ses enfants.
* `Main.java` : point d'entrée construisant une arborescence et appelant `decrire()`.

---

## 4. Rôle des opérations sur chaque élément

| Méthode | Comportement sur `TXT` / `PDF` (*Leaf*) | Comportement sur `Dossier` (*Composite*) |
| :--- | :--- | :--- |
| `decrire()` | Affiche le `nom` et le `type` du fichier | Affiche le `nom` et le `type` du dossier, puis appelle `decrire()` sur chaque élément contenu |
| `ajouter(element)` | Lève `UnsupportedOperationException` | Ajoute l'élément à la liste interne du dossier |
| `supprimer(element)` | Lève `UnsupportedOperationException` | Retire l'élément de la liste interne du dossier |
| `obtenir(index)` | Lève `UnsupportedOperationException` | Retourne l'élément situé à l'indice `index` |

---

## 5. Compilation et exécution

Depuis le dossier contenant les fichiers `.java` :

```bash
javac *.java
java Main