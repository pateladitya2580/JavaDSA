package DSA.Graph.Questions.Algorithm.Prim_s_Algorithm;

import java.util.PriorityQueue;

//LeetCode 1584 . Min Cost to Connect All Points
public class Question1 {

    class Solution {

        // Node, Parent aur Distance ko store karne ke liye Triplet class
        public class triplet implements Comparable<triplet> {

            int node;
            int parent;
            int dis;

            triplet(int node, int parent, int dis) {
                this.node = node;
                this.parent = parent;
                this.dis = dis;
            }

            // PriorityQueue mein minimum distance wala node pehle aayega
            @Override
            public int compareTo(triplet t) {

                // Agar distance same hai toh node ke basis par compare karo
                if (this.dis == t.dis)
                    return Integer.compare(this.node, t.node);

                // Minimum distance ko priority do
                return Integer.compare(this.dis, t.dis);
            }
        }

        public int minCostConnectPoints(int[][] points) {

            int n = points.length; // Total points (0 se n-1 tak)

            // Minimum distance wala node nikalne ke liye Min Heap
            PriorityQueue<triplet> pq = new PriorityQueue<>();

            // Starting node 0 ko distance 0 ke saath PQ mein add karo
            pq.add(new triplet(0, -1, 0));

            int sum = 0; // MST ki total minimum cost store karega

            // Check karega ki kaunsa node MST mein include ho chuka hai
            boolean[] vis = new boolean[n];

            // Jab tak PriorityQueue empty nahi hoti tab tak process karo
            while (pq.size() > 0) {

                // PQ se minimum distance wala triplet nikalo
                triplet top = pq.remove();

                int node = top.node, parent = top.parent, dist = top.dis;

                // Agar node pehle se visited hai toh usko skip karo
                if (vis[node] == true) continue;

                // Current node ko connect karne ki cost total sum mein add karo
                sum += dist;

                // Current node ko MST mein include karke visited mark karo
                vis[node] = true;

                // Current node se sabhi points ko check karo
                for (int i = 0; i < n; i++) {

                    // Current node ko khud se connect nahi kar sakte
                    if (i == node) continue;

                    // Jo point already MST mein include hai usko skip karo
                    if (vis[i] == true) continue;

                    // Current node ke coordinates nikalo
                    int x1 = points[node][0], y1 = points[node][1];

                    // Dusre point ke coordinates nikalo
                    int x2 = points[i][0], y2 = points[i][1];

                    // Dono points ke beech Manhattan Distance calculate karo
                    int mDis = Math.abs(x2 - x1) + Math.abs(y2 - y1);

                    // Neighbour node ko uski distance ke saath PQ mein add karo
                    pq.add(new triplet(i, node, mDis));
                }
            }

            // MST ki total minimum cost return karo
            return sum;
        }
    }

    static void main(String[] args) {

    }
}
