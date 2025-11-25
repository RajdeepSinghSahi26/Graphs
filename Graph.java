package graphs;


import java.util.*;

public class Graph
{

    private final int V;
    private final List<List<Integer>> adj;

    public Graph(int V)
    {
        this.V = V;
        adj = new ArrayList<>();
        for (int i = 0; i < V; i++)
            adj.add(new ArrayList<>());
    }

    public void addEdge(int u, int v) 
    {
        adj.get(u).add(v);
    }
    
    public List<Integer> getAdj(int u) {
        return adj.get(u);
    }

    public int getVertices() {
        return V;
    }

    public void printGraph() 
    {
        for (int i = 0; i < V; i++) 
        {
            System.out.print(i + " -> ");
            for (int node : adj.get(i))
                System.out.print(node + " ");
            System.out.println();
        }
    }
    

}
