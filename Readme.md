# INF4067 — Devoir sur les patrons de conception structurels (Adapter & Composite)

## 1. Présentation générale

Ce dépôt regroupe les exercices et implémentations réalisés dans le cadre du module **INF4067** autour de deux **patrons de conception structurels** (*Structural Design Patterns*) en **Java** :

* **Adapter (Adaptateur)** : adapter une classe existante dont l'interface ou la logique ne correspond pas directement à celle attendue par le client, sans modifier l'existant.
* **Composite** : organiser des objets en structures arborescentes (*partie-tout*) afin de manipuler uniformément des éléments simples (*Leaf*) et des groupes d'éléments (*Composite*) via une interface commune.

---

## 2. Arborescence du dépôt

```text
INF4067_Devoir_Patron_Structurels/
├── README.md                  # Documentation globale du devoir (ce fichier)
├── Adapter/
│   ├── Exemple 2/             # Adaptation d'une liste doublement chaînée (DList) vers une pile (Stack)
│   └── Exemple 3/             # Adaptation d'un rectangle (Rectangle) vers l'interface carré (ISquare)
└── Composite/
    ├── ComponentSF.java       # Interface commune (*Component*) du système de fichiers
    ├── Fichier.java           # Sous-interface spécialisée pour les fichiers
    ├── TXT.java               # Feuille (*Leaf*) : fichier texte
    ├── PDF.java               # Feuille (*Leaf*) : fichier PDF
    ├── Dossier.java           # Composé (*Composite*) : répertoire contenant des ComponentSF
    ├── Main.java              # Programme client de démonstration et de test
    └── Readme.md              # Documentation spécifique au module Composite
```
## 3. Synthèse des travaux réalisés
### Patron Adapter
#### 1.Problématique: 
Permettre à un client de travailler avec une interface attendue (Target) tout en s'appuyant sur une classe existante (Adaptee) ayant une autre interface, sans modifier la classe existante ni casser le client.
#### 2.Exemple 2 (DList $\rightarrow$ Stack):
Stack définit les opérations attendues d'une pile (push, pop, top).DList fournit les opérations d'une liste doublement chaînée (DNode, insertions/suppressions en tête et en queue, accès aux extrémités).L'adaptateur (DListImpStack) fait le lien entre l'interface Stack et l'implémentation DList, utilisé par une classe cliente (Gestion).

#### 3.Exemple 3 (DList $\rightarrow$ Stack):
- Programme (Client) manipule l'interface ISquare (setSide, perimeter, area).

- Square fournit une implémentation directe de ISquare.

- Rectangle (Adaptee) manipule largeur, hauteur, périmètre et aire d'un rectangle.

- RectImpSquare (Adapter) implémente ISquare et délègue à Rectangle (en passant side pour la largeur et la hauteur).
### Patron Composite
#### 1. Problématique

Manipuler des éléments individuels et des structures composées (répertoires contenant des fichiers et d'autres sous-répertoires) de la même manière, avec un couplage faible et sans multiplier les conditions (`if` / `instanceof`) dans le code client.

#### 2. Modélisation et implémentation (`Composite/`)

- **`ComponentSF`** : interface commune exposant `decrire()`, `ajouter(...)`, `supprimer(...)` et `obtenir(int index)`.
- **`Fichier`** : interface étendant `ComponentSF` pour représenter les fichiers.
- **`TXT` et `PDF`** : classes concrètes (*Leaf*) affichant leur `nom` et leur `type` (`"txt"` / `"pdf"`), et levant une exception `UnsupportedOperationException` sur les opérations réservées aux composites.
- **`Dossier`** : classe concrète (*Composite*, `type = "dossier"`) maintenant une liste de `ComponentSF`, gérant l'ajout, la suppression et l'accès par indice, et propageant récursivement `decrire()` à tous ses éléments.
- **`Main`** : assemble une arborescence de dossiers et de fichiers (`TXT`, `PDF`) et déclenche `decrire()` via `ComponentSF`.

## 4. Compilation et exécution (exemple avec `Composite`)

Depuis le dossier `Composite` :

```bash
javac *.java
java Main
```