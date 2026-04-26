package tp7;

import java.util.*;

/**
 * Programme principal du TP7 - Algorithme A*.
 * Auteur : [Prénom NOM] - Groupe [N°] - GLSI 2 - 2025/2026
 */
public class Main {

    private static final String ETUDIANT =
            "Hammami Islem - Groupe 2° - TP7 A* - GLSI 2 - 2025/2026";
    private static final String LINE = "=".repeat(70);

    private static void banner(String title) {
        System.out.println();
        System.out.println(LINE);
        System.out.println(" " + ETUDIANT);
        System.out.println(" " + title);
        System.out.println(LINE);
        System.out.println();
    }

    private static void printResult(AStar.Result r) {
        System.out.println("Chemin optimal     : " + String.join(" → ", r.path));
        System.out.printf ("Coût total         : %.0f km%n", r.cost);
        System.out.println("Nœuds développés   : " + r.developed);
    }

    private static void runAStar(String label, Map<String, Double> h, boolean extend) {
        banner(label);
        Graph g = Data.buildBaseGraph();
        if (extend) Data.extendGraph(g);
        g.applyHeuristics(h);
        AStar.Result r = AStar.run(g, "Tunis", "Tozeur", true);
        printResult(r);
    }

    private static void runComparison() {
        banner("Question 3 - Comparaison UCS / Best-First / A*");

        System.out.println("\n--- UCS ---");
        Graph g1 = Data.buildBaseGraph();
        g1.applyHeuristics(Data.baseHeuristics());
        AStar.Result r1 = UCS.run(g1, "Tunis", "Tozeur", true);

        System.out.println("\n--- Best-First Search ---");
        Graph g2 = Data.buildBaseGraph();
        g2.applyHeuristics(Data.baseHeuristics());
        AStar.Result r2 = BestFirst.run(g2, "Tunis", "Tozeur", true);

        System.out.println("\n--- A* ---");
        Graph g3 = Data.buildBaseGraph();
        g3.applyHeuristics(Data.baseHeuristics());
        AStar.Result r3 = AStar.run(g3, "Tunis", "Tozeur", false);

        System.out.println("\n+--------------+----------------------------------------+--------+--------+");
        System.out.println("| Algorithme   | Chemin                                 | Coût   | Nœuds  |");
        System.out.println("+--------------+----------------------------------------+--------+--------+");
        System.out.printf ("| UCS          | %-38s | %4.0f   | %4d   |%n",
                String.join(" → ", r1.path), r1.cost, r1.developed);
        System.out.printf ("| Best-First   | %-38s | %4.0f   | %4d   |%n",
                String.join(" → ", r2.path), r2.cost, r2.developed);
        System.out.printf ("| A*           | %-38s | %4.0f   | %4d   |%n",
                String.join(" → ", r3.path), r3.cost, r3.developed);
        System.out.println("+--------------+----------------------------------------+--------+--------+");
    }

    public static void main(String[] args) {
        // Q1 - Trace de A* avec heuristique d'origine
        runAStar("Question 1 - A* (h d'origine) : Tunis -> Tozeur",
                Data.baseHeuristics(), false);

        // Q2.b - Modification h(Gafsa) = 500
        Map<String, Double> hModif = Data.baseHeuristics();
        hModif.put("Gafsa", 500.0);
        runAStar("Question 2.b - A* avec h(Gafsa) = 500", hModif, false);

        // Q3 - Comparaison
        runComparison();

        // Q4 - Extension du graphe
        runAStar("Question 4 - A* sur graphe étendu (Gabes, El Kef)",
                Data.extendedHeuristics(), true);
    }
}
