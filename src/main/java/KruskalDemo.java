import java.util.*;

// Clase para representar una arista
class Edge implements Comparable<Edge> {
    int src, dest, weight;
    Edge(int s, int d, int w) {
        src = s; dest = d; weight = w;
    }
    @Override
    public int compareTo(Edge other) {
        return this.weight - other.weight;
    }
}

public class KruskalDemo {
    static final int INF = Integer.MAX_VALUE;

    
    static int primMST(int[][] graph, int start) {
        int V = graph.length;
        int[] key = new int[V];
        boolean[] used = new boolean[V];
        int[] parent = new int[V];

        Arrays.fill(key, INF);
        key[start] = 0; parent[start] = -1;

        for (int count = 0; count < V - 1; count++) {
            int u = minKey(key, used);
            used[u] = true;

            for (int v = 0; v < V; v++) {
                if (graph[u][v] != INF && !used[v] && graph[u][v] < key[v]) {
                    key[v] = graph[u][v];
                    parent[v] = u;
                }
            }
        }

        int total = 0;
        System.out.println("\nAristas MST (Prim) desde vértice " + start + ":");
        for (int i = 0; i < V; i++) {
            if (parent[i] != -1) {
                System.out.println(parent[i] + " - " + i + " : " + graph[i][parent[i]]);
                total += graph[i][parent[i]];
            }
        }
        System.out.println("Costo total Prim = " + total);
        return total;
    }

    static int minKey(int[] key, boolean[] used) {
        int min = INF, minIndex = -1;
        for (int v = 0; v < key.length; v++) {
            if (!used[v] && key[v] < min) {
                min = key[v];
                minIndex = v;
            }
        }
        return minIndex;
    }

    
    static int kruskalMST(List<Edge> edges, int V) {
        Collections.sort(edges);
        int[] parent = new int[V];
        for (int i = 0; i < V; i++) parent[i] = i;

        int total = 0;
        int count = 0;
        int descartadas = 0;

        System.out.println("\nAristas MST (Kruskal):");
        for (Edge e : edges) {
            int setU = find(parent, e.src);
            int setV = find(parent, e.dest);

            if (setU != setV) { // no forma ciclo
                System.out.println(e.src + " - " + e.dest + " : " + e.weight);
                total += e.weight;
                union(parent, setU, setV);
                count++;
                if (count == V - 1) break;
            } else {
                descartadas++;
            }
        }
        System.out.println("Costo total Kruskal = " + total);
        System.out.println("Aristas descartadas por ciclo = " + descartadas);
        return total;
    }

    static int find(int[] parent, int i) {
        if (parent[i] != i) parent[i] = find(parent, parent[i]);
        return parent[i];
    }

    static void union(int[] parent, int x, int y) {
        int rootX = find(parent, x);
        int rootY = find(parent, y);
        parent[rootX] = rootY;
    }

   
    public static void main(String[] args) {
       
        int[][] graph = {
            {INF, 6,   1,   5,   INF, INF},
            {6,   INF, 2,   INF, 5,   INF},
            {1,   2,   INF, 2,   6,   INF},
            {5,   INF, 2,   INF, INF, 4},
            {INF, 5,   6,   INF, INF, 3},
            {INF, INF, INF, 4,   3,   INF}
        };

        
        List<Edge> edges = Arrays.asList(
            new Edge(0,1,6), new Edge(0,2,1), new Edge(0,3,5),
            new Edge(1,2,2), new Edge(1,4,5),
            new Edge(2,3,2), new Edge(2,4,6),
            new Edge(3,5,4),
            new Edge(4,5,3)
        );

        // Ejecutar Prim desde 0 y 2
        int costoPrim0 = primMST(graph, 0);
        int costoPrim2 = primMST(graph, 2);

        
        int costoKruskal = kruskalMST(edges, 6);

        System.out.println("Costo Prim (desde 0): " + costoPrim0);
        System.out.println("Costo Prim (desde 2): " + costoPrim2);
        System.out.println("Costo Kruskal: " + costoKruskal);
    }
}
