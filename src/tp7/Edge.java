package tp7;

/** Arête pondérée entre deux nœuds. */
public class Edge {
    public final Node src;
    public final Node dst;
    public final double weight;

    public Edge(Node src, Node dst, double weight) {
        this.src = src;
        this.dst = dst;
        this.weight = weight;
    }
}
