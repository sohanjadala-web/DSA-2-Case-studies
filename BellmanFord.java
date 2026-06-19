import java.util.*;

class Edge {
    int u, v, weight;

    Edge(int u, int v, int w) {
        this.u = u;
        this.v = v;
        this.weight = w;
    }
}

public class BellmanFord {

    static int[] bellmanFord(int n, List<Edge> edges, int source) {
        int[] dist = new int[n];

        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[source] = 0;

        // V-1 iterations
        for (int i = 0; i < n - 1; i++) {
            for (Edge e : edges) {
                if (dist[e.u] != Integer.MAX_VALUE &&
                        dist[e.u] + e.weight < dist[e.v]) {
                    dist[e.v] = dist[e.u] + e.weight;
                }
            }
        }

        // Negative cycle detection
        for (Edge e : edges) {
            if (dist[e.u] != Integer.MAX_VALUE &&
                    dist[e.u] + e.weight < dist[e.v]) {
                System.out.println("Negative cycle detected");
                return null;
            }
        }

        return dist;
    }

    public static void main(String[] args) {

        // Hardcoded input (no Scanner error)
        int n = 5;

        List<Edge> edges = new ArrayList<>();
        edges.add(new Edge(0, 1, 2));
        edges.add(new Edge(0, 2, 4));
        edges.add(new Edge(1, 2, -3));
        edges.add(new Edge(1, 3, 1));
        edges.add(new Edge(2, 3, 2));
        edges.add(new Edge(3, 4, 3));

        int source = 0;

        int[] dist = bellmanFord(n, edges, source);

        if (dist != null) {
            System.out.println("Shortest distances from source:");
            for (int i = 0; i < n; i++) {
                if (dist[i] == Integer.MAX_VALUE)
                    System.out.println("Node " + i + " : INF");
                else
                    System.out.println("Node " + i + " : " + dist[i]);
            }
        }
    }
}