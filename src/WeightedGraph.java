import java.util.HashMap;
import java.util.Map;

public class WeightedGraph<V> {
    private Map<V, Vertex<V>> vertices = new HashMap<>();

    public void addVertex(V data) {
        vertices.putIfAbsent(data, new Vertex<>(data));
    }

    public void addEdge(V source, V dest, double weight) {
        addVertex(source);
        addVertex(dest);
        vertices.get(source).addAdjacentVertex(vertices.get(dest), weight);
        vertices.get(dest).addAdjacentVertex(vertices.get(source), weight);
    }

    public Vertex<V> getVertex(V data) { return vertices.get(data); }
    public Map<V, Vertex<V>> getVertices() { return vertices; }
}