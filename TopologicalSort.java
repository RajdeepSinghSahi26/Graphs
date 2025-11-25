package graphs;
import java.util.*;
public class TopologicalSort 
{
    public void topologicalSort(Graph g)
     {
        boolean[] visited = new boolean[g.getVertices()];
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < g.getVertices(); i++) {
            if (!visited[i]) {
                topologicalSortHelper(g, i, visited, stack);
         
        System.out.print("Topological Sort: ");
        while (!stack.isEmpty()) {
            System.out.print(stack.pop() + " ");
        }
        System.out.println();
    }
}
     }
        
    private void topologicalSortHelper(Graph g, int u, boolean[] visited, Stack<Integer> stack)
     {
        visited[u] = true;

        for (int v : g.getAdj(u)) {
            if (!visited[v]) {
                topologicalSortHelper(g, v, visited, stack);
            }
        }

        stack.push(u);
    }

        }