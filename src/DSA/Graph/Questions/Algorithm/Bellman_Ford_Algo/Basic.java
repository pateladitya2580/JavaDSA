package DSA.Graph.Questions.Algorithm.Bellman_Ford_Algo;
import java.util.Arrays;
/*
Bellman-Ford Algorithm (shortest distance from source node to other nodes is a
distance array)

Dijkstra -> directed graph , undirected graph par lagta hai
Bellman  -> directed graph par sirf lagta hai or ye negative cycle dicted kar ke
            deta hai( ham undirected graph ko directed graph bana kar ye use kar
            sakte hai)

Negative cycle ->Negative cycle ek aisa directed cycle hota hai jisme sabhi edges
                 ke weights ka sum 0 se kam (negative) ho.

                 Aasaan shabdon mein: agar aap kisi vertex se shuru karke edges ke
                 saath ghumte hue wapas usi vertex par aate hain, aur total cost/
                 distance negative ho jaaye, to woh negative cycle hai.
 */
public class Basic {
        public static int[] bellmanFord(int V, int[][] edges, int src) {

            int[] dist = new int[V];

            Arrays.fill(dist, Integer.MAX_VALUE);
            dist[src] = 0;

            // Step 1: Relax all edges V-1 times
            for (int i = 1; i < V; i++) {

                for (int[] edge : edges) {

                    int u = edge[0];
                    int v = edge[1];
                    int wt = edge[2];

                    if (dist[u] != Integer.MAX_VALUE &&
                            dist[u] + wt < dist[v]) {

                        dist[v] = dist[u] + wt;
                    }
                }
            }

            // Step 2: Negative cycle detection
            for (int[] edge : edges) {

                int u = edge[0];
                int v = edge[1];
                int wt = edge[2];

                if (dist[u] != Integer.MAX_VALUE &&
                        dist[u] + wt < dist[v]) {

                    return new int[]{-1};
                }
            }

            return dist;
        }

        public static void main(String[] args) {

            int V = 5;

            int[][] edges = {
                    {0, 1, 2},
                    {0, 2, 4},
                    {1, 2, -3},
                    {1, 3, 2},
                    {2, 4, 2},
                    {3, 4, 3}
            };

            int src = 0;

            int[] ans = bellmanFord(V, edges, src);

            System.out.println("Shortest Distance:");

            System.out.println(Arrays.toString(ans));
        }
}
// Bellman-Ford Algorithm

// 1. Create a dist[] array of size V.

// 2. Initialize all distances with Integer.MAX_VALUE.

// 3. Set source node distance to 0.

// 4. Run a loop V-1 times to find the shortest distances.
// Traverse all edges.
// Extract u (source), v (destination) and wt (weight).
// Check whether dist[u] is not infinity.
// If dist[u] + wt < dist[v], update dist[v].

// 5. Run one additional iteration over all edges
//    to detect a negative weight cycle.

// 6. If any distance can still be reduced,
//    return -1 (negative cycle exists).

// 7. Otherwise, return the dist[] array.

// Core Formula:
// dist[v] = Math.min(dist[v], dist[u] + wt);

// Time Complexity: O(V * E)
// Space Complexity: O(V)