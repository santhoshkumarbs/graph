import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GenericGraph<T> {
    private Map<T, List<T>> adjacencyList;

    public GenericGraph() {
        adjacencyList = new HashMap<>();
    }

    public void addVertex(T v) {
        adjacencyList.putIfAbsent(v, new ArrayList<>());
    }

    public void addEdge(T v, T e) {
        addVertex(v);
        addVertex(e);
        adjacencyList.get(v).add(e);
        adjacencyList.get(e).add(v);
    }

    public void printGraph() {
        for (T v : adjacencyList.keySet()) {
            System.out.print("Node " + v + ": ");
            for (T e : adjacencyList.get(v)) {
                System.out.print(e + " ");
            }
            System.out.println();
        }
    }
}
