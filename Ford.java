import java.util.*;

public class SmartRouteCO4 {

    static final int INF = 99999;

    // Dijkstra Algorithm
    static void dijkstra(int[][] graph, int source) {
        int n = graph.length;
        int[] dist = new int[n];
        boolean[] visited = new boolean[n];

        Arrays.fill(dist, INF);
        dist[source] = 0;

        for (int count = 0; count < n - 1; count++) {
            int u = -1, min = INF;

            for (int i = 0; i < n; i++) {
                if (!visited[i] && dist[i] < min) {
                    min = dist[i];
                    u = i;
                }
            }

            visited[u] = true;

            for (int v = 0; v < n; v++) {
                if (!visited[v] && graph[u][v] != 0 &&
                        dist[u] + graph[u][v] < dist[v]) {
                    dist[v] = dist[u] + graph[u][v];
                }
            }
        }

        System.out.println("===== DIJKSTRA SHORTEST PATH =====");
        for (int i = 0; i < n; i++) {
            System.out.println("City " + i + " Distance = " + dist[i]);
        }
    }

    // Bellman-Ford Algorithm
    static void bellmanFord(int[][] edges, int vertices, int source) {
        int[] dist = new int[vertices];
        Arrays.fill(dist, INF);
        dist[source] = 0;

        for (int i = 1; i < vertices; i++) {
            for (int[] edge : edges) {
                int u = edge[0];
                int v = edge[1];
                int w = edge[2];

                if (dist[u] != INF && dist[u] + w < dist[v]) {
                    dist[v] = dist[u] + w;
                }
            }
        }

        System.out.println("\n===== BELLMAN-FORD SHORTEST PATH =====");
        for (int i = 0; i < vertices; i++) {
            System.out.println("City " + i + " Distance = " + dist[i]);
        }
    }

    // Floyd-Warshall Algorithm
    static void floydWarshall(int[][] graph) {
        int n = graph.length;
        int[][] dist = new int[n][n];

        for (int i = 0; i < n; i++)
            dist[i] = graph[i].clone();

        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (dist[i][k] != INF &&
                        dist[k][j] != INF &&
                        dist[i][k] + dist[k][j] < dist[i][j]) {

                        dist[i][j] = dist[i][k] + dist[k][j];
                    }
                }
            }
        }

        System.out.println("\n===== FLOYD-WARSHALL ALL PAIRS SHORTEST PATH =====");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (dist[i][j] == INF)
                    System.out.print("INF ");
                else
                    System.out.print(dist[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {

        System.out.println("===== SMARTROUTE TRANSPORTATION NETWORK =====\n");

        int[][] graph = {
                {0, 10, 15, 0, 0},
                {10, 0, 35, 25, 0},
                {15, 35, 0, 30, 20},
                {0, 25, 30, 0, 10},
                {0, 0, 20, 10, 0}
        };

        dijkstra(graph, 0);

        int[][] edges = {
                {0, 1, 10},
                {0, 2, 15},
                {1, 3, 25},
                {2, 4, 20},
                {4, 3, 10}
        };

        bellmanFord(edges, 5, 0);

        int[][] fwGraph = {
                {0, 10, 15, INF, INF},
                {10, 0, 35, 25, INF},
                {15, 35, 0, 30, 20},
                {INF, 25, 30, 0, 10},
                {INF, INF, 20, 10, 0}
        };

        floydWarshall(fwGraph);

        System.out.println("\nRoute Optimization Completed Successfully.");
    }
}
