package graphs;

import java.util.Arrays;

public class MAIN {
     public static void main(String[] args) {
        Graph g = new Graph(5);
        g.addEdge(0, 1);
        g.addEdge(0, 4);
        g.addEdge(1, 2);
        g.addEdge(1, 3);
        g.addEdge(1, 4);
        g.addEdge(2, 3);
        g.addEdge(3, 4);

        g.printGraph();


        BFS bfs = new BFS();
        bfs.bfs(g, 0);
       WeightedGraph gg = new WeightedGraph(5); 
               gg.addEdge(0,1,10);
        gg.addEdge(0,4,5);
        gg.addEdge(1,2,1);
        gg.addEdge(4,1,3);
        gg.addEdge(4,2,9);
        gg.addEdge(2,3,4);

        Dijkstra dj = new Dijkstra();
        int[] dist = dj.dijkstra(gg, 0);
        System.out.println("Distances from 0: " + Arrays.toString(dist));
    }
    
}
