package graphs;

import java.util.*;

class Edge {
    int src, dest, weight;

    Edge(int s, int d, int w) {
        this.src = s;
        this.dest = d;
        this.weight = w;
    }
}

public class BellmanFord {

    public static void bellmanFord(List<Edge> edges, int V, int source) {
        int[] dist = new int[V];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[source] = 0;

        // Step 1: Relax edges V-1 times
        for (int i = 0; i < V - 1; i++) {
            for (Edge e : edges) {
                if (dist[e.src] != Integer.MAX_VALUE &&
                        dist[e.src] + e.weight < dist[e.dest]) {

                    dist[e.dest] = dist[e.src] + e.weight;
                }
            }
        }

        // Step 2: Check for negative weight cycle
        for (Edge e : edges) {
            if (dist[e.src] != Integer.MAX_VALUE &&
                    dist[e.src] + e.weight < dist[e.dest]) {

                System.out.println("Negative cycle detected!");
                return;
            }
        }

        // Print final distances
        for (int v = 0; v < V; v++) {
            System.out.println("Distance to " + v + " = " + dist[v]);
        }
    }

    public static void main(String[] args) {
        List<Edge> edges = new ArrayList<>();

        edges.add(new Edge(0, 1, 5));
        edges.add(new Edge(0, 2, 2));
        edges.add(new Edge(2, 1, -4));
        edges.add(new Edge(1, 3, 3));
        edges.add(new Edge(2, 3, 2));

        bellmanFord(edges, 4, 0);

    }
}
