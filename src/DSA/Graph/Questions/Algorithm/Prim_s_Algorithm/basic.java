package DSA.Graph.Questions.Algorithm.Prim_s_Algorithm;
//Prim's Algorithm undirected weighted graph par lagta hai with one component
import java.util.*;
public class basic {
    // Triplet class: Node, Parent aur Distance store karegi
    static class triplet implements Comparable<triplet> {

        int node;
        int parent;
        int dis;

        triplet(int node, int parent, int dis) {
            this.node = node;
            this.parent = parent;
            this.dis = dis;
        }

        // Minimum distance wala triplet pehle niklega
        @Override
        public int compareTo(triplet t) {

            if (this.dis == t.dis)
                return Integer.compare(this.node, t.node);

            return Integer.compare(this.dis, t.dis);
        }
    }

    static void prims(int V, List<List<int[]>> adj) {

        // Minimum distance wala triplet nikalne ke liye Min Heap
        PriorityQueue<triplet> pq = new PriorityQueue<>();

        // Node visited hai ya nahi check karne ke liye
        boolean[] vis = new boolean[V];

        // MST ki edges store karne ke liye
        List<String> mst = new ArrayList<>();

        // Starting node 0, parent -1 aur distance 0
        pq.add(new triplet(0, -1, 0));

        int sum = 0;

        while (!pq.isEmpty()) {

            // Minimum distance wala triplet nikalo
            triplet top = pq.remove();

            int node = top.node;
            int parent = top.parent;
            int dist = top.dis;

            // Agar node already visited hai toh skip karo
            if (vis[node] == true) continue;

            // Current node ko MST mein include karo
            vis[node] = true;

            // Current node ki distance total cost mein add karo
            sum += dist;

            // Parent aur current node ke beech MST edge store karo
            if (parent != -1) {
                mst.add(parent + " -> " + node + " (Weight: " + dist + ")");
            }

            // Current node ke saare neighbours check karo
            for (int[] edge : adj.get(node)) {

                int neighbour = edge[0];
                int weight = edge[1];

                // Already visited neighbour ko skip karo
                if (vis[neighbour] == true) continue;

                // Neighbour ko parent aur distance ke saath PQ mein add karo
                pq.add(new triplet(neighbour, node, weight));
            }
        }

        // MST ki selected edges print karo
        System.out.println("MST Edges:");

        for (String edge : mst) {
            System.out.println(edge);
        }

        // Total minimum cost print karo
        System.out.println("Minimum Cost: " + sum);
    }

    static void main(String[] args) {
        int V = 5;

        // Adjacency List create karo
        List<List<int[]>> adj = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }

        // Undirected weighted edges add karo

        adj.get(0).add(new int[]{1, 2});
        adj.get(1).add(new int[]{0, 2});

        adj.get(0).add(new int[]{3, 6});
        adj.get(3).add(new int[]{0, 6});

        adj.get(1).add(new int[]{2, 3});
        adj.get(2).add(new int[]{1, 3});

        adj.get(1).add(new int[]{3, 8});
        adj.get(3).add(new int[]{1, 8});

        adj.get(1).add(new int[]{4, 5});
        adj.get(4).add(new int[]{1, 5});

        adj.get(2).add(new int[]{4, 7});
        adj.get(4).add(new int[]{2, 7});

        // Prim's Algorithm call karo
        prims(V, adj);
    }
}
/*
MST Edges:
0 -> 1 (Weight: 2)
1 -> 2 (Weight: 3)
1 -> 4 (Weight: 5)
0 -> 3 (Weight: 6)

Minimum Cost: 16

Prim's Algorithm – Basic Logic (Node + Parent + Distance)
Goal: Graph ke saare nodes ko minimum total cost mein connect
karna, bina cycle banaye. Isse Minimum Spanning Tree (MST) kehte hain.

Step-by-step Logic
1. Sabse pehle ek PriorityQueue banao jo minimum distance wala triplet
   pehle return kare.
2. Starting node 0 ko PQ mein add karo:
   pq.add(new triplet(0, -1, 0));

   Yahan:
   - node = 0
   - parent = -1 (starting node ka koi parent nahi)
   - dis = 0
3. PQ se minimum distance wala triplet nikalo.
4. Check karo ki current node already visited hai ya nahi.
   - Agar visited hai toh continue karo.
   - Otherwise aage process karo.
5. Current node ko visited mark karo.
6. Current node ki distance ko total MST cost (sum) mein add karo.
7. Agar parent -1 nahi hai, toh parent → node MST ki selected edge hogi.
8. Current node ke saare neighbours traverse karo.
   - Agar neighbour already visited hai toh skip karo.
   - Otherwise neighbour ko uske parent aur edge weight ke saath PQ mein add karo.
9. PQ empty hone tak ye process repeat karo.
10. Finally, sum return karo. Ye MST ki minimum total cost hogi.
 */