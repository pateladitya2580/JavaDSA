package DSA.Graph.Questions.Algorithm.Dijkstra_s_Algo;
import java.util.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

//LeetCode 743. Network Delay Time
public class Question1 {

    class Solution {

        // Pair class: Node aur us tak pahunchne ka time store karegi
        public class pair implements Comparable<pair> {

            int node;
            int time;

            pair(int node, int time) {
                this.node = node;
                this.time = time;
            }

            // Priority Queue mein minimum time wala pair pehle aayega
            public int compareTo(pair t) {

                // Agar time same hai, toh node ke basis par sorting hogi
                if (this.time == t.time) return this.node - t.node;

                // Minimum time wala pair pehle process hoga
                //return this.time - t.time ;
                return Integer.compare(this.time,t.time);
            }
        }

        public int networkDelayTime(int[][] times, int n, int src) {

            // Adjacency List create karo
            List<List<pair>> adj = new ArrayList<>();

            // 1-based indexing ke liye n+1 lists banayi hain
            for (int i = 0; i <= n; i++) {
                adj.add(new ArrayList<pair>());
            }

            // Adjacency List Creation
            for (int i = 0; i < times.length; i++) {

                // Current edge ka source, destination aur time nikalo
                int u = times[i][0];
                int v = times[i][1];
                int time = times[i][2];
                adj.get(u).add(new pair(v, time));
            }

            // Dijkstra's Algorithm

            // Har node tak pahunchne ka shortest time store karega
            int[] shortest_time = new int[n + 1];

            // Initially sabhi nodes ka distance infinity rakho
            Arrays.fill(shortest_time, Integer.MAX_VALUE);

            // Source node tak pahunchne ka time 0 hai
            shortest_time[src] = 0;

            // Minimum time wala pair nikalne ke liye Priority Queue
            PriorityQueue<pair> pq = new PriorityQueue<>();

            // Source node ko 0 time ke saath Priority Queue mein add karo
            pq.add(new pair(src, 0));

            // Jab tak Priority Queue empty nahi hoti
            while (pq.size() > 0) {

                // Minimum time wala pair nikalo
                pair top = pq.remove();

                int node = top.node;
                int time = top.time;

                // Agar current time pehle se stored shortest time se zyada hai
                // Toh is outdated pair ko skip karo
                if (time > shortest_time[node]) continue;

                // Current node ke saare neighbours par traverse karo
                for (pair p : adj.get(node)) {

                    // Current node se neighbour tak pahunchne ka total time
                    int total_time = top.time + p.time;

                    // Check karo ki naya time purane time se kam hai ya nahi
                    if (total_time < shortest_time[p.node]) {

                        // Neighbour ka shortest time update karo
                        shortest_time[p.node] = total_time;

                        // Updated time ke saath neighbour ko Priority Queue mein add karo
                        pq.add(new pair(p.node, total_time));
                    }
                }
            }

            // Question ke according maximum shortest time return karna hai

            int max = -1;

            // Sabhi nodes ka shortest time check karo
            for (int i = 1; i <= n; i++) {

                // Agar koi node unreachable hai toh -1 return karo
                if (shortest_time[i] == Integer.MAX_VALUE) return -1;

                // Sabhi nodes mein maximum shortest time find karo
                max = Math.max(max, shortest_time[i]);
            }

            // Maximum shortest time return karo
            return max;
        }
    }

    static void main(String[] args) {

    }
}
