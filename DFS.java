package graphs;
    
public class DFS 
{
    public void dfs(Graph g, int start) {
        boolean[] visited = new boolean[g.getVertices()];
        System.out.print("DFS Traversal: ");
        dfsHelper(g, start, visited);
        System.out.println();
    }

    private void dfsHelper(Graph g, int u, boolean[] visited) {
        visited[u] = true;
        System.out.print(u + " ");

        for (int v : g.getAdj(u)) {
            if (!visited[v]) {
                dfsHelper(g, v, visited);
            }
        }
    }
}
