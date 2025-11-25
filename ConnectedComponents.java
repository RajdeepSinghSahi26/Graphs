package graphs;

import java.util.ArrayList;
import java.util.Scanner;

public class ConnectedComponents
{

    private static int numberOfComponents(ArrayList<Integer>[] adj)
    {
        int n = adj.length;
        boolean[] visited = new boolean[n];
        int count = 0;

        for (int i = 0; i < n; i++)
        {
            if (!visited[i])
            {
                // Start a new DFS spin
                dfs(adj, visited, i);
                count++;
            }
        }
        return count;
    }

    private static void dfs(ArrayList<Integer>[] adj, boolean[] visited, int node) {
        visited[node] = true;
        for (int neighbor : adj[node]) {
            if (!visited[neighbor]) {
                dfs(adj, visited, neighbor);
            }
        }
    }


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int m = scanner.nextInt();
        ArrayList<Integer>[] adj = (ArrayList<Integer>[])new ArrayList[n];
        for (int i = 0; i < n; i++) {
            adj[i] = new ArrayList<Integer>();
        }
        for (int i = 0; i < m; i++) {
            int x, y;
            x = scanner.nextInt();
            y = scanner.nextInt();
            adj[x - 1].add(y - 1);
            adj[y - 1].add(x - 1);
        }
        System.out.println(numberOfComponents(adj));
    }
}

