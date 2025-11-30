public class Main {
    public static void main(String[] args) {

        System.out.println("Graph  - Adjacency List");
        Graph graph = new Graph(3);

        graph.addEdge(0, 1);
        graph.addEdge(1, 2);
        graph.addEdge(2, 0);

        graph.printGraph();

        System.out.println("**************");

        System.out.println("Generic Graph  - Adjacency List");
        GenericGraph<String> genericGraph = new GenericGraph<>();
        genericGraph.addEdge("A", "B");
        genericGraph.addEdge("B", "C");
        genericGraph.addEdge("C", "A");

        genericGraph.printGraph();

        System.out.println("**************");

        System.out.println("Graph  - Adjacency Matrix");
        AdjacencyMatrixGraph adjacencyMatrixGraph = new AdjacencyMatrixGraph(3);
        adjacencyMatrixGraph.addEdge(0, 1);
        adjacencyMatrixGraph.addEdge(1, 2);
        adjacencyMatrixGraph.addEdge(2, 0);

        adjacencyMatrixGraph.printGraph();

    }
}
