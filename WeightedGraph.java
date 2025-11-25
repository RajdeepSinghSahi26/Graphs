package graphs;
import java.util.*;

public class WeightedGraph {
    private final int V;
    private final List<List<Edge>> adj;

    public WeightedGraph(int V) {
        this.V = V;
        adj = new ArrayList<>();
        for (int i = 0; i < V; i++)
            adj.add(new ArrayList<>());
    }

    public void addEdge(int u, int v, int weight) {
        adj.get(u).add(new Edge(v, weight));
    }

    public List<Edge> getAdj(int u) {
        return adj.get(u);
    }

    public int getV() {
        return V;
    }

    public void printGraph() {
        for (int i = 0; i < V; i++) {
            System.out.print(i + " -> ");
            for (Edge edge : adj.get(i))
                System.out.print("(" + edge.to+ ", " + edge.weight + ") ");
            System.out.println();
        }
    }

    public static class Edge {
        int to, weight;

        Edge(int to, int weight) {
            this.to = to;
            this.weight = weight;
        }
    }
}   