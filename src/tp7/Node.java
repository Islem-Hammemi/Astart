package tp7;

/**
 * Représente un nœud (ville) du graphe.
 * Contrainte de conception : h(n) n'est pas calculée ici, elle est
 * injectée depuis l'extérieur via Graph.applyHeuristics().
 */
public class Node implements Comparable<Node> {

    public final String name;
    public double g;          // coût réel depuis le départ
    public double h;          // heuristique (injectée)
    public double f;          // f = g + h
    public Node parent;       // pour reconstruire le chemin

    public Node(String name) {
        this.name = name;
        reset();
    }

    public void reset() {
        this.g = Double.POSITIVE_INFINITY;
        this.h = 0;
        this.f = Double.POSITIVE_INFINITY;
        this.parent = null;
    }

    @Override
    public int compareTo(Node other) {
        // Ordre utilisé par la PriorityQueue : f croissant,
        // départage par nom pour un comportement déterministe.
        int cmp = Double.compare(this.f, other.f);
        if (cmp != 0) return cmp;
        return this.name.compareTo(other.name);
    }

    @Override
    public String toString() {
        return String.format("%s(g=%.0f h=%.0f f=%.0f)", name, g, h, f);
    }
}
