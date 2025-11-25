package graphs;

import java.util.*;

public class BFS {
    public void bfs(Graph g, int start) {
        boolean[] visited = new boolean[g.getVertices()];
        Queue<Integer> queue = new LinkedList<>();

        visited[start] = true;
        queue.add(start);

        System.out.print("BFS Traversal: ");

        while (!queue.isEmpty())
         {
            int u = queue.poll();
            System.out.print(u + " ");

            for (int v : g.getAdj(u)) 
            {
                if (!visited[v])
                 {
                    visited[v] = true;
                    queue.add(v);
                }
            }
        }
        System.out.println();
    }
}

