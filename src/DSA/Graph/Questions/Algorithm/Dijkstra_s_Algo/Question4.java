package DSA.Graph.Questions.Algorithm.Dijkstra_s_Algo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

//LeetCode 787. Cheapest Flights Within K Stops
public class Question4 {

    class Solution {

        // Ek node se uske neighbour tak jaane ki information
        public class pair {
            int node;
            int cost;

            pair(int node, int cost) {
                this.node = node;
                this.cost = cost;
            }
        }

        // PriorityQueue mein node, total cost aur stops store karenge
        public class triplet implements Comparable<triplet> {

            int node;
            int cost;
            int stops;

            triplet(int node, int cost, int stops) {
                this.node = node;
                this.cost = cost;
                this.stops = stops;
            }

            // PriorityQueue mein pehle kam stops wale triplet ko priority milegi
            // Agar stops equal hain, toh kam cost wale triplet ko priority milegi
            public int compareTo(triplet t) {

                if (this.stops == t.stops)
                    return Integer.compare(this.cost, t.cost);

                return Integer.compare(this.stops, t.stops);
            }
        }

        public int findCheapestPrice(int n, int[][] edges, int src, int dst, int k) {

            // Adjacency List banayi
            List<List<pair>> adj = new ArrayList<>();

            for (int i = 0; i < n; i++) {
                adj.add(new ArrayList<>());
            }

            // Directed graph mein flights add ki
            for (int i = 0; i < edges.length; i++) {

                int from = edges[i][0];
                int to = edges[i][1];
                int price = edges[i][2];

                adj.get(from).add(new pair(to, price));
            }

            // Har node tak pahunchne ka minimum cost store karenge
            int[] ans = new int[n];

            Arrays.fill(ans, Integer.MAX_VALUE);

            // Source tak pahunchne ka cost zero hai
            ans[src] = 0;

            // PriorityQueue mein triplet store karenge
            PriorityQueue<triplet> pq = new PriorityQueue<>();

            // Starting node ka cost aur stops zero hain
            pq.add(new triplet(src, 0, 0));

            while (pq.size() > 0) {

                // PriorityQueue se sabse kam priority value wala triplet nikala
                triplet top = pq.remove();

                int node = top.node;
                int cost = top.cost;
                int stops = top.stops;

                // Maximum allowed flights use ho chuki hain
                if (stops == k + 1) continue;

                // Current node ke saare neighbours check karenge
                for (pair p : adj.get(node)) {

                    // Current cost + neighbour tak jaane ka ticket price
                    int total_cost = cost + p.cost;

                    // Agar neighbour tak naya cost kam hai
                    if (total_cost < ans[p.node]) {

                        // Minimum cost update karo
                        ans[p.node] = total_cost;

                        // Neighbour ko updated cost aur stops ke saath PQ mein add karo
                        pq.add(new triplet(p.node, total_cost, stops + 1));
                    }
                }
            }

            // Agar destination tak koi valid route nahi mila
            if (ans[dst] == Integer.MAX_VALUE) return -1;

            return ans[dst];
        }
    }

    static void main(String[] args) {

    }
}
