import java.util.*;

public class DijkstraSearch<V> extends Search<V> {
    private Map<Vertex<V>, Double> distTo = new HashMap<>();
    private PriorityQueue<Node<V>> pq = new PriorityQueue<>();

    private record Node<V>(Vertex<V> vertex, double dist) implements Comparable<Node<V>> {
        public int compareTo(Node<V> o) { return Double.compare(dist, o.dist); }
    }

    public DijkstraSearch(WeightedGraph<V> graph, V startData) {
        super(graph.getVertex(startData));
        for (Vertex<V> v : graph.getVertices().values()) distTo.put(v, Double.POSITIVE_INFINITY);

        Vertex<V> start = graph.getVertex(startData);
        distTo.put(start, 0.0);
        pq.add(new Node<>(start, 0.0));

        while (!pq.isEmpty()) {
            Vertex<V> v = pq.poll().vertex;
            if (marked.contains(v)) continue;
            marked.add(v);

            for (var entry : v.getAdjacentVertices().entrySet()) {
                Vertex<V> neighbor = entry.getKey();
                double weight = entry.getValue();
                if (distTo.get(neighbor) > distTo.get(v) + weight) {
                    distTo.put(neighbor, distTo.get(v) + weight);
                    edgeTo.put(neighbor, v);
                    pq.add(new Node<>(neighbor, distTo.get(neighbor)));
                }
            }
        }
    }

    public double getDistanceTo(Vertex<V> v) {
        return distTo.getOrDefault(v, Double.POSITIVE_INFINITY);
    }
}