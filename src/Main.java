public class Main {
    public static void main(String[] args) {
        WeightedGraph<String> graph = new WeightedGraph<>();

        graph.addEdge("Astana", "Almaty", 1200.0);
        graph.addEdge("Astana", "Shymkent", 1500.0);
        graph.addEdge("Almaty", "Shymkent", 700.0);
        graph.addEdge("Astana", "Karaganda", 200.0);
        graph.addEdge("Karaganda", "Almaty", 1000.0);

        System.out.println("--- Проверка Дейкстры (Кратчайший путь по весам) ---");
        DijkstraSearch<String> dijkstra = new DijkstraSearch<>(graph, "Astana");
        Vertex<String> targetDijkstra = graph.getVertex("Shymkent");
        System.out.println("Путь до Shymkent: " + dijkstra.pathTo(targetDijkstra));
        System.out.println("Расстояние: " + dijkstra.getDistanceTo(targetDijkstra));

        System.out.println("\n--- Проверка BFS (Обход по количеству ребер) ---");
        BreadthFirstSearch<String> bfs = new BreadthFirstSearch<>(graph, "Astana");
        Vertex<String> targetBfs = graph.getVertex("Shymkent");
        System.out.println("Путь до Shymkent (BFS): " + bfs.pathTo(targetBfs));
    }
}