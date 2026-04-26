# TP7 — Algorithme A\*

**Module :** Fondements de l'IA — GLSI 2 — Semestre 4 — 2025/2026
**Enseignant :** M. Mohamed Lassoued
**Auteur :** [Prénom NOM] — Groupe [N°]
**Langage :** Java (sans dépendance externe)

---

## Description

Mini-GPS Tunisie : recherche du chemin optimal entre deux villes tunisiennes
à l'aide de l'algorithme **A\***. Le programme implémente également **UCS**
et **Best-First Search** pour la comparaison expérimentale (Question 3).

## Structure du projet

```
TP7-AStar/
├── README.md
├── .gitignore
└── src/
    └── tp7/
        ├── Node.java        # Classe Node (id, g, h, f, parent)
        ├── Edge.java        # Arête pondérée
        ├── Graph.java       # Liste d'adjacence + injection de h(n)
        ├── Data.java        # Définition du graphe routier de Tunisie
        ├── AStar.java       # Algorithme A* avec trace
        ├── UCS.java         # Uniform Cost Search
        ├── BestFirst.java   # Best-First Search (greedy)
        └── Main.java        # Programme principal
```

## Compilation et exécution

Prérequis : **JDK ≥ 11**.

```bash
cd src
javac tp7/*.java
java tp7.Main
```

Le programme affiche successivement :

1. **Q1** — Trace complète de A\* (Tunis → Tozeur) avec heuristique d'origine.
2. **Q2.b** — Trace de A\* avec `h(Gafsa) = 500`.
3. **Q3** — Comparaison UCS / Best-First / A\* (tableau récapitulatif).
4. **Q4** — Trace de A\* sur le graphe étendu (avec Gabès et El Kef).

Chaque section commence par votre nom et votre groupe, ce qui permet
d'utiliser directement les sorties console comme captures d'écran pour
le rapport.

## Résultats attendus

| Algorithme | Chemin                                     | Coût  | Nœuds développés |
|------------|--------------------------------------------|-------|------------------|
| UCS        | Tunis → Kairouan → Gafsa → Tozeur          | 450   | 5                |
| Best-First | Tunis → Kairouan → Gafsa → Tozeur          | 450   | 3                |
| **A\***    | Tunis → Kairouan → Gafsa → Tozeur          | **450** | **4**          |

## Choix de conception

- **`Node` ne stocke pas h(n) en dur** : la valeur est injectée depuis une
  table externe via `Graph.applyHeuristics(Map<String, Double>)`. Cela
  permet de changer la destination, ou de tester plusieurs heuristiques
  (manuelle, Haversine, perturbée) sans modifier la structure du graphe.
- L'**open list** est une `PriorityQueue<Node>` ordonnée par `f(n)`
  croissant ; le `compareTo` de `Node` départage les égalités par nom.
- La **closed list** est un `LinkedHashSet<String>` (ordre d'insertion
  préservé pour l'affichage de la trace).
- Les entrées obsolètes dans la file (lorsqu'un meilleur `g` est trouvé)
  sont ignorées via une vérification d'identité avec `openMap`.

## Lien rapport

Le rapport d'analyse (3-4 pages, format PDF) accompagne ce dépôt.
