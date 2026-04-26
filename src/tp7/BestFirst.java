package tp7;

import java.util.*;

/**
 * Best-First Search (greedy) — pour la comparaison Q3.
 * Sélectionne uniquement selon h(n), ignore le coût accumulé g(n).
 */
public class BestFirst {

    public static AStar.Result run(Graph graph, String startName, String goalName, boolean verbose) {
        graph.reset();
        Node start = graph.getNode(startName);
        Node goal  = graph.getNode(goalName);

        start.g = 0;

        PriorityQueue<Node> open = new PriorityQueue<>(Comparator.comparingDouble(n -> n.h));
        Set<String> visited = new HashSet<>();
        Set<String> closed  = new LinkedHashSet<>();

        open.add(start);
        visited.add(start.name);
        int iteration = 0;

        while (!open.isEmpty()) {
            Node current = open.poll();
            iteration++;

            if (verbose) {
                System.out.printf("[BestFirst Itér %d] Nœud : %s (h=%.0f, g=%.0f) | closed=%s%n",
                        iteration, current.name, current.h, current.g, closed);
            }

            if (current.name.equals(goal.name)) {
                closed.add(current.name);
                return new AStar.Result(reconstructPath(current), current.g, closed.size());
            }

            closed.add(current.name);

            for (Edge e : graph.neighbors(current)) {
                Node v = e.dst;
                if (visited.contains(v.name)) continue;
                visited.add(v.name);
                v.g = current.g + e.weight;
                v.parent = current;
                open.add(v);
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
