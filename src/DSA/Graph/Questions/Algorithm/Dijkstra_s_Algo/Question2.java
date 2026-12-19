package DSA.Graph.Questions.Algorithm.Dijkstra_s_Algo;

import java.util.*;

//LeetCode 1514 .Path with Maximum Probability
public class Question2 {

    class Solution {

        // Pair class: Node aur us tak pahunchne ki probability store karegi
        public class pair implements Comparable<pair> {

            int node;
            double prob;

            pair(int node, double prob) {
                this.node = node;
                this.prob = prob;
            }

            // Priority Queue mein maximum probability wala pair pehle aayega
            public int compareTo(pair p) {

                // Agar probability same hai, toh node ke basis par sorting hogi
                if (this.prob == p.prob) return this.node - p.node;

                // Probability ke basis par ascending order mein sorting
                return Double.compare(this.prob, p.prob);
            }
        }

        public double maxProbability(int n, int[][] edges, double[] succProb, int start, int end) {

            // Adjacency List create karo
            List<List<pair>> adj = new ArrayList<>();

            // Har node ke liye empty list banao
            for (int i = 0; i < n; i++) adj.add(new ArrayList<>());

            // Adjacency List Creation
            for (int i = 0; i < edges.length; i++) {

                // Current edge ka source aur destination nikalo
                int u = edges[i][0], v = edges[i][1];

                // Current edge ki success probability nikalo
                double prob = succProb[i];

                // Undirected graph hai, isliye dono directions mein edge add karo
                adj.get(u).add(new pair(v, prob));
                adj.get(v).add(new pair(u, prob));
            }

            // Har node tak pahunchne ki maximum probability store karo
            double[] ans = new double[n];

            // Initially sabhi nodes ki probability 0 rakho
            Arrays.fill(ans, 0.0);

            // Starting node ki probability 1.0 hogi
            ans[start] = 1.0;

            // Maximum probability wala pair pehle nikalne ke liye Max Priority Queue
            PriorityQueue<pair> pq = new PriorityQueue<>(Collections.reverseOrder());

            // Starting node ko probability 1 ke saath add karo
            pq.add(new pair(start, 1));

            // Jab tak Priority Queue empty nahi hoti
            while (pq.size() > 0) {

                // Maximum probability wala pair nikalo
                pair top = pq.remove();

                int node = top.node;
                double probility = top.prob;

                // Agar current probability stored probability se kam hai
                // Toh outdated entry ko skip karo
                if (probility < ans[node]) continue;

                // Current node ke saare neighbours par traverse karo
                for (pair p : adj.get(node)) {

                    // Current path ki probability ko edge probability se multiply karo
                    double maxPro = top.prob * p.prob;

                    // Check karo ki nayi probability purani probability se zyada hai ya nahi
                    if (maxPro > ans[p.node]) {

                        // Neighbour ki maximum probability update karo
                        ans[p.node] = maxPro;

                        // Updated probability ke saath neighbour ko Priority Queue mein add karo
                        pq.add(new pair(p.node, maxPro));
                    }
                }
            }

            // Destination node tak pahunchne ki maximum probability return karo
            return ans[end];
        }
    }

    static void main(String[] args) {

    }
}
