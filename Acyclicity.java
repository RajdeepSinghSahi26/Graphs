package graphs;

import java.util.ArrayList;
import java.util.Scanner;

public class Acyclicity {

    private static int acyclic(ArrayList<Integer>[] adj) {
        int n = adj.length;
        int[] state = new int[n];

        for (int i = 0; i < n; i++) {
            if (state[i] == 0) {
                if (dfs(adj, state, i)) {
                    return 1;
                }
            }
        }
        return 0;
    }

    private static boolean dfs(ArrayList<Integer>[] adj, int[] state, int node) {
        state[node] = 1;

        for (int next : adj[node]) {
            if (state[next] == 1) {
                return true;
            }
            if (state[next] == 0) {
                if (dfs(adj, state, next)) {
                    return true;
                }
            }
        }

        state[node] = 2;
        return false;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int m = scanner.nextInt();

        ArrayList<Integer>[] adj = (ArrayList<Integer>[]) new ArrayList[n];
        for (int i = 0; i < n; i++) {
            adj[i] = new ArrayList<>();
        }

        for (int i = 0; i < m; i++) {
            int x = scanner.nextInt();
            int y = scanner.nextInt();
            adj[x - 1].add(y - 1);
        }

        System.out.println(acyclic(adj));
    }
}

