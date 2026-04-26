package tp7;

import java.util.*;

/** Algorithme A* avec affichage de la trace d'exécution. */
public class AStar {

    public static class Result {
        public final List<String> path;
        public final double cost;
        public final int developed;

        public Result(List<String> path, double cost, int developed) {
            this.path = path;
            this.cost = cost;
            this.developed = developed;
        }
    }

    public static Result run(Graph graph, String startName, String goalName, boolean verbose) {
        graph.reset();
        // Note : les heuristiques doivent être réappliquées avant l'appel
        // car reset() remet h à 0.

        Node start = graph.getNode(startName);
        Node goal  = graph.getNode(goalName);

        start.g = 0;
        start.f = start.g + start.h;

        // Open list = file de priorité ordonnée par f croissant
        PriorityQueue<Node> open = new PriorityQueue<>();
        Map<String, Node> openMap = new HashMap<>();
        open.add(start);
        openMap.put(start.name, start);

        // Closed list
        Set<String> closed = new LinkedHashSet<>();
        int iteration = 0;

        while (!open.isEmpty()) {
            // Extraire le nœud de plus faible f valide (skip entrées obsolètes)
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
                System.out.println("=== Itération " + iteration + " ===");
                System.out.printf("Nœud courant : %s | g=%.0f h=%.0f f=%.0f%n",
                        current.name, current.g, current.h, current.f);
            }

            if (current.name.equals(goal.name)) {
                closed.add(current.name);
                if (verbose) {
                    System.out.println("Open list  : " + formatOpen(openMap.values()));
                    System.out.println("Closed list: " + formatClosed(closed));
                    System.out.println(">>> Destination atteinte !\n");
                }
                return new Result(reconstructPath(current), current.g, closed.size());
            }

            closed.add(current.name);

            for (Edge e : graph.neighbors(current)) {
                Node v = e.dst;
                if (closed.contains(v.name)) continue;
                double gNew = current.g + e.weight;
                if (gNew < v.g) {
                    v.g = gNew;
                    v.parent = current;
                    v.f = v.g + v.h;
                    openMap.put(v.name, v);
                    open.add(v);
                }
            }

            if (verbose) {
                System.out.println("Open list  : " + formatOpen(openMap.values()));
                System.out.println("Closed list: " + formatClosed(closed));
                System.out.println();
            }
        }

        return new Result(null, Double.POSITIVE_INFINITY, closed.size());
    }

    private static List<String> reconstructPath(Node n) {
        LinkedList<String> path = new LinkedList<>();
        for (Node c = n; c != null; c = c.parent) path.addFirst(c.name);
        return path;
    }

    private static String formatOpen(Collection<Node> open) {
        List<Node> sorted = new ArrayList<>(open);
        Collections.sort(sorted);
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < sorted.size(); i++) {
            if (i > 0) sb.append(", ");
            sb.append(String.format("%s(f=%.0f)", sorted.get(i).name, sorted.get(i).f));
        }
        return sb.append("]").toString();
    }

    private static String formatClosed(Set<String> closed) {
        return closed.toString();
    }
}
