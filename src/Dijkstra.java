import java.util.*;

public class Dijkstra {

    static final int V = 9;

    int minDistance(int[] dist, boolean[] visited) {

        int min = Integer.MAX_VALUE;
        int minIndex = -1;

        for (int v = 0; v < V; v++) {

            if (!visited[v] && dist[v] <= min) {

                min = dist[v];
                minIndex = v;
            }
        }

        return minIndex;
    }

    void printSolution(int[] dist, int[] parent) {

        System.out.println("Vertex\tDistance\tParent");

        for (int i = 0; i < V; i++) {

            System.out.println(i + "\t\t" + dist[i] + "\t\t" + parent[i]);
        }

        System.out.println("\nShortest Path Tree:");

        for (int i = 1; i < V; i++) {

            System.out.println(parent[i] + " -> " + i);
        }
    }

    void dijkstra(int[][] graph, int src) {

        int[] dist = new int[V];

        boolean[] visited = new boolean[V];

        int[] parent = new int[V];

        Arrays.fill(dist, Integer.MAX_VALUE);

        Arrays.fill(parent, -1);

        dist[src] = 0;

        for (int count = 0; count < V - 1; count++) {

            int u = minDistance(dist, visited);

            visited[u] = true;

            for (int v = 0; v < V; v++) {

                if (!visited[v] &&
                        graph[u][v] != 0 &&
                        dist[u] != Integer.MAX_VALUE &&
                        dist[u] + graph[u][v] < dist[v]) {

                    dist[v] = dist[u] + graph[u][v];
                    parent[v] = u;
                }
            }
        }

        printSolution(dist, parent);
    }

    public static void main(String[] args) {

        int[][] graph = {

                {0,4,0,0,0,0,0,8,0},
                {4,0,8,0,0,0,0,11,0},
                {0,8,0,7,0,4,0,0,2},
                {0,0,7,0,9,14,0,0,0},
                {0,0,0,9,0,10,0,0,0},
                {0,0,4,14,10,0,2,0,0},
                {0,0,0,0,0,2,0,1,6},
                {8,11,0,0,0,0,1,0,7},
                {0,0,2,0,0,0,6,7,0}

        };

        Dijkstra obj = new Dijkstra();

        obj.dijkstra(graph,0);
    }
}