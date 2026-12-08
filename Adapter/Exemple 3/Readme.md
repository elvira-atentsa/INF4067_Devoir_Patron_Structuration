# Patron de structuration : Adapter (Adaptateur) — Exemple `ISquare` / `Rectangle`

## 1. Objectif du projet

Ce mini-projet illustre le patron de conception structurel **Adapter** à travers un cas concret : permettre à un client (`Programme`) qui attend l'interface `ISquare` pour manipuler des carrés d'utiliser une classe existante `Rectangle` **sans modifier `Rectangle` ni l'interface `ISquare`**.

---

## 2. Problématique résolue

* **`Programme` (Client)** sait manipuler uniquement des objets conformes à l'interface `ISquare` (`setSide`, `perimeter`, `area`).
* **`Rectangle` (Adaptee)** gère des rectangles (`setDimensions(width, height)`, `getPerimeter()`, `getArea()`), dont l'interface et la logique à deux dimensions ne correspondent pas directement à celles d'un carré défini par un seul côté.
* Modifier `Rectangle` pour y ajouter une logique spécifique aux carrés risquerait d'alourdir ou de casser son comportement existant.
* **`RectImpSquare` (Adapter)** fait le pont : il implémente `ISquare` et traduit les appels d'un carré vers `Rectangle` (en passant `side` pour la largeur et la hauteur dans `setDimensions(side, side)`).

---

## 3. Structure des fichiers

* `ISquare.java` : interface cible (*Target*) définissant les opérations attendues pour un carré.
* `Square.java` : implémentation directe de `ISquare`.
* `Rectangle.java` : classe existante (*Adaptee*) gérant un rectangle.
* `RectImpSquare.java` : adaptateur (*Adapter*) implémentant `ISquare` et déléguant à `Rectangle`.
* `Programme.java` : classe cliente utilisant `ISquare`.
* `Main.java` : point d'entrée assemblant les composants et exécutant les tests.

---

## 4. Correspondance des opérations (`ISquare` $\leftrightarrow$ `Rectangle`)

| Opération `ISquare` | Rôle sur le carré | Traduction dans `RectImpSquare` |
| :--- | :--- | :--- |
| `setSide(double side)` | Fixer la longueur du côté | `rectangle.setDimensions(side, side)` |
| `perimeter()` | Calculer le périmètre | `rectangle.getPerimeter()` |
| `area()` | Calculer l'aire | `rectangle.getArea()` |

---

## 5. Compilation et exécution

Depuis le dossier contenant les fichiers `.java` :

```bash
javac *.java
java Main