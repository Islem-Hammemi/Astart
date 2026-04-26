package tp7;

import java.util.*;

/** Définition du graphe routier de Tunisie + heuristiques. */
public class Data {

    public static Graph buildBaseGraph() {
        Graph g = new Graph();
        g.addEdge("Tunis",    "Sousse",   140);
        g.addEdge("Tunis",    "Kairouan", 160);
        g.addEdge("Sousse",   "Kairouan",  90);
        g.addEdge("Sousse",   "Sfax",     130);
        g.addEdge("Kairouan", "Gafsa",    200);
        g.addEdge("Sfax",     "Gafsa",    150);
        g.addEdge("Gafsa",    "Tozeur",    90);
        return g;
    }

    /** Heuristique : distance à vol d'oiseau (km) vers Tozeur. */
    public static Map<String, Double> baseHeuristics() {
        Map<String, Double> h = new LinkedHashMap<>();
        h.put("Tunis",    400.0);
        h.put("Sousse",   300.0);
        h.put("Kairouan", 250.0);
        h.put("Sfax",     230.0);
        h.put("Gafsa",    100.0);
        h.put("Tozeur",     0.0);
        return h;
    }

    /** Question 4 : ajout de Gabès et El Kef. */
    public static Graph extendGraph(Graph g) {
        g.addEdge("Sfax",   "Gabes",   75);
        g.addEdge("Gabes",  "Gafsa",  130);
        g.addEdge("Tunis",  "El Kef", 170);
        g.addEdge("El Kef", "Kairouan", 110);
        return g;
    }

    public static Map<String, Double> extendedHeuristics() {
        Map<String, Double> h = baseHeuristics();
        h.put("Gabes",  180.0);
        h.put("El Kef", 320.0);
        return h;
    }
}
