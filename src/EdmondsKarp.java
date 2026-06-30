import java.util.*;

public class EdmondsKarp {

    static final int V = 7;

    boolean bfs(int[][] residual, int s, int t, int[] parent) {

        boolean[] visited = new boolean[V];

        Queue<Integer> queue = new LinkedList<>();
        queue.add(s);

        visited[s] = true;
        parent[s] = -1;

        while (!queue.isEmpty()) {

            int u = queue.poll();

            for (int v = 0; v < V; v++) {

                if (!visited[v] && residual[u][v] > 0) {

                    queue.add(v);
                    parent[v] = u;
                    visited[v] = true;
                }
            }
        }

        return visited[t];
    }

    void dfs(int[][] residual, int s, boolean[] visited) {

        visited[s] = true;

        for (int i = 0; i < V; i++) {

            if (residual[s][i] > 0 && !visited[i])
                dfs(residual, i, visited);
        }
    }

    void edmondsKarp(int[][] graph, int source, int sink) {

        int[][] residual = new int[V][V];

        for (int i = 0; i < V; i++)
            for (int j = 0; j < V; j++)
                residual[i][j] = graph[i][j];

        int[] parent = new int[V];

        int maxFlow = 0;

        while (bfs(residual, source, sink, parent)) {

            int pathFlow = Integer.MAX_VALUE;

            for (int v = sink; v != source; v = parent[v]) {

                int u = parent[v];
                pathFlow = Math.min(pathFlow, residual[u][v]);
            }

            for (int v = sink; v != source; v = parent[v]) {

                int u = parent[v];
                residual[u][v] -= pathFlow;
                residual[v][u] += pathFlow;
            }

            maxFlow += pathFlow;
        }

        System.out.println("Maximum Flow = " + maxFlow);

        boolean[] visited = new boolean[V];
        dfs(residual, source, visited);

        char[] node = {'A','B','C','D','E','F','G'};

        System.out.println("\nMinimum Cut Edges:");

        for (int i = 0; i < V; i++) {

            for (int j = 0; j < V; j++) {

                if (visited[i] && !visited[j] && graph[i][j] > 0) {

                    System.out.println(node[i] + " -> " + node[j]);
                }
            }
        }
    }

    public static void main(String[] args) {

        int[][] graph = {


                {0,10,5,0,0,0,0},
                {0,0,15,10,0,0,0},
                {0,0,0,10,10,0,0},
                {0,0,0,0,0,10,0},
                {0,0,0,0,0,10,10},
                {0,0,0,0,0,0,10},
                {0,0,0,0,0,0,0}

        };

        EdmondsKarp obj = new EdmondsKarp();

        obj.edmondsKarp(graph,0,6);
    }
}