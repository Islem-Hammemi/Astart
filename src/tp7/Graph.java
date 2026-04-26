package tp7;

import java.util.*;

/** Graphe non orienté pondéré, représenté par liste d'adjacence. */
public class Graph {

    private final Map<String, Node> nodes = new LinkedHashMap<>();
    private final Map<String, List<Edge>> adj = new HashMap<>();

    public Node addNode(String name) {
        return nodes.computeIfAbsent(name, n -> {
            adj.put(n, new ArrayList<>());
            return new Node(n);
        });
    }

    public void addEdge(String a, String b, double weight) {
        Node na = addNode(a);
        Node nb = addNode(b);
        adj.get(a).add(new Edge(na, nb, weight));
        adj.get(b).add(new Edge(nb, na, weight));   // graphe non orienté
    }

    public Node getNode(String name) {
        return nodes.get(name);
    }

    public List<Edge> neighbors(Node n) {
        return adj.getOrDefault(n.name, Collections.emptyList());
    }

    public Collection<Node> getNodes() {
        return nodes.values();
    }

    public void reset() {
        for (Node n : nodes.values()) n.reset();
    }

    /**
     * Injecte les valeurs h(n) depuis une table externe
     * (séparation entre topologie et fonction d'évaluation).
     */
    public void applyHeuristics(Map<String, Double> table) {
        for (Map.Entry<String, Double> e : table.entrySet()) {
            Node n = nodes.get(e.getKey());
            if (n != null) n.h = e.getValue();
        }
    }
}
