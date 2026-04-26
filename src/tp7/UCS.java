package tp7;

import java.util.*;

/**
 * Uniform Cost Search — pour la comparaison Q3.
 * Sélectionne le nœud de plus faible g(n), ignore l'heuristique.
 */
public class UCS {

    public static AStar.Result run(Graph graph, String startName, String goalName, boolean verbose) {
        graph.reset();
        Node start = graph.getNode(startName);
        Node goal  = graph.getNode(goalName);

        start.g = 0;
        start.f = 0;   // pas d'heuristique

        PriorityQueue<Node> open = new PriorityQueue<>(Comparator.comparingDouble(n -> n.g));
        Map<String, Node> openMap = new HashMap<>();
        open.add(start);
        openMap.put(start.name, start);

        Set<String> closed = new LinkedHashSet<>();
        int iteration = 0;

        while (!open.isEmpty()) {
            Node current = null;
            while (!open.isEmpty()) {
                Node candidate = open.poll();
                if (openMap.get(candidate.name) == candidate) {
                    current = candidate;
                    break;
                }
            }
            if (current == null) break;
            openMap.remove(current.name);
            iteration++;

            if (verbose) {
                System.out.printf("[UCS Itér %d] Nœud : %s (g=%.0f) | closed=%s%n",
                        iteration, current.name, current.g, closed);
            }

            if (current.name.equals(goal.name)) {
                closed.add(current.name);
                return new AStar.Result(reconstructPath(current), current.g, closed.size());
            }

            closed.add(current.name);

            for (Edge e : graph.neighbors(current)) {
                Node v = e.dst;
                if (closed.contains(v.name)) continue;
                double gNew = current.g + e.weight;
                if (gNew < v.g) {
                    v.g = gNew;
                    v.parent = current;
                    openMap.put(v.name, v);
                    open.add(v);
                }
            }
        }
        return new AStar.Result(null, Double.POSITIVE_INFINITY, closed.size());
    }

    private static List<String> reconstructPath(Node n) {
        LinkedList<String> path = new LinkedList<>();
        for (Node c = n; c != null; c = c.parent) path.addFirst(c.name);
        return path;
    }
}
