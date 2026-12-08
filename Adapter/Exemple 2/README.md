# Patron de structuration : Adapter (Adaptateur) — Exemple `Stack` / `DList`

## 1. Objectif du projet

Ce mini-projet illustre le patron de conception structurel **Adapter** (*Adaptateur de classe* par héritage) à travers un cas classique : permettre à une classe cliente (`Gestion`) qui manipule une pile (`Stack`) d'utiliser une liste doublement chaînée existante (`DList`) **sans modifier `DList`** ni changer l'interface attendue (`Stack`).

---

## 2. Problématique résolue

* **`Gestion` (Client)** sait travailler uniquement avec l'interface `Stack` (`push`, `pop`, `top`).
* **`DList` (Adaptee)** propose déjà des opérations de liste doublement chaînée (`insertHead`, `insertTail`, `removeHead`, `removeTail`, `getHead`, `getTail`, `insert`, `remove`), mais ne respecte pas directement l'interface `Stack.
* Modifier `DList` risquerait d'introduire des régressions ailleurs et d'enfreindre le principe *Ouvert/Fermé* (*OCP*).
* **`DListImpStack` (Adapter)** fait le pont : elle hérite de `DList` (`extends DList`) et implémente `Stack` (`implements Stack`), en traduisant les opérations LIFO de la pile vers la fin (*Tail*) de la liste.

---

## 3. Structure des fichiers

* `Stack.java` : interface cible (*Target*) définissant les opérations de pile (`push`, `pop`, `top`).
* `DList.java` : implémentation d'une liste doublement chaînée (*Adaptee*) incluant `DNode`.
* `DListImpStack.java` : adaptateur par héritage reliant `DList` à l'interface `Stack`.
* `Gestion.java` : classe cliente utilisant une `Stack` pour empiler, consulter et dépiler des éléments.
* `Main.java` : point d'entrée assemblant les composants et exécutant le scénario de test.

---

## 4. Correspondance des opérations (`Stack` $\leftrightarrow$ `DList`)

| Opération `Stack` | Rôle sur la pile (LIFO) | Délégation dans `DListImpStack` |
| :--- | :--- | :--- |
| `push(Object o)` | Empiler un élément au sommet | `insertTail(o)` |
| `top()` | Consulter le sommet sans le retirer | `getTail()` |
| `pop()` | Retirer et renvoyer l'élément au sommet | `removeTail()` |

---

## 5. Compilation et exécution

Depuis le dossier contenant les fichiers `.java` :

```bash
javac *.java
java Main