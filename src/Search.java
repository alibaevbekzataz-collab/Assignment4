import java.util.*;

public class Search<V> {
    protected Set<Vertex<V>> marked = new HashSet<>();
    protected Map<Vertex<V>, Vertex<V>> edgeTo = new HashMap<>();
    protected Vertex<V> source;

    public Search(Vertex<V> source) { this.source = source; }

    public boolean hasPathTo(V data) {
        for (Vertex<V> v : marked) {
            if (v.getData().equals(data)) return true;
        }
        return false;
    }

    public Iterable<V> pathTo(Vertex<V> target) {
        if (!marked.contains(target)) return null;
        LinkedList<V> path = new LinkedList<>();
        for (Vertex<V> x = target; x != null; x = edgeTo.get(x)) {
            path.addFirst(x.getData());
        }
        return path;
    }
}