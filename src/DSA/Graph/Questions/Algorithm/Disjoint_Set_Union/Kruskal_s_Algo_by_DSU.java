package DSA.Graph.Questions.Algorithm.Disjoint_Set_Union;

import java.util.PriorityQueue;

//Kruskal's Algorithm (Minimum Spanning Tree)
public class Kruskal_s_Algo_by_DSU {
    //LeetCode 1584. Min Cost to Connect All Points

    class Solution {

        // parents[i] batata hai ki node i ka parent kaun hai.
        // Initially har node khud ka parent hoga.
        static int[] parents;

        // size[i] batata hai ki node i ke representative/root
        // ke under total kitne nodes present hain.
        // Initially har node ka size 1 hoga.
        static int[] size;


        // ------------------------------------------------
        // LEADER FUNCTION
        // ------------------------------------------------

        int leader(int u) {

            // Agar kisi node ka parent wahi node hai,
            // iska matlab ye node apne group ka root/leader hai.
            if (parents[u] == u) return u;

            // Agar u khud root nahi hai,
            // toh uske parent ka leader find karenge.
            // Recursion tab tak chalega jab tak root nahi milta.
            return leader(parents[u]);
        }


        // ------------------------------------------------
        // UNION FUNCTION (UNION BY SIZE)
        // ------------------------------------------------

        void union(int u, int v) {

            // Dono nodes ke actual leaders find karo.
            // Direct u aur v ko connect nahi karna,
            // unke respective groups ke roots ko connect karna hai.
            int a = leader(u);
            int b = leader(v);

            // Agar dono ke leaders different hain,
            // iska matlab dono alag-alag components mein hain.
            if (a != b) {

                // Check karenge kis component ka size bada hai.
                if (size[a] > size[b]) {

                    // Chhote component ke root ko
                    // bade component ke root se connect kar do.
                    parents[b] = a;

                    // Ab dono components merge ho gaye hain.
                    // Isliye bade component ka size update karenge.
                    size[a] += size[b];

                } else {

                    // Agar b ka size bada ya equal hai,
                    // toh a ko b ke under connect kar denge.
                    parents[a] = b;

                    // Merged component ka size update.
                    size[b] += size[a];
                }
            }
        }


        // ------------------------------------------------
        // TRIPLET CLASS
        // ------------------------------------------------

        // Har edge ke andar 3 information store hongi:
        // u  = First point/node
        // v  = Second point/node
        // wt = Dono points ke beech Manhattan Distance

        public class edge implements Comparable<edge> {

            int u;
            int v;
            int wt;

            edge(int u, int v, int wt) {

                this.u = u;
                this.v = v;
                this.wt = wt;
            }

            // PriorityQueue ko batayenge ki kaunsi edge
            // sabse pehle process honi chahiye.

            public int compareTo(edge t) {

                // Agar dono edges ka weight equal hai,
                // toh smaller u wali edge ko priority milegi.
                if (this.wt == t.wt) return this.u - t.u;

                // Otherwise smaller weight wali edge
                // PriorityQueue se pehle remove hogi.
                return Integer.compare(this.wt, t.wt);
            }
        }


        // ------------------------------------------------
        // MAIN FUNCTION
        // ------------------------------------------------

        public int minCostConnectPoints(int[][] points) {

            // Total points = Total graph nodes.
            int n = points.length;


            // ------------------------------------------------
            // STEP 1: DSU INITIALIZATION
            // ------------------------------------------------

            parents = new int[n];
            size = new int[n];

            for (int i = 0; i < n; i++) {

                // Initially har node apna khud ka parent hai.
                // Matlab har node ek separate component hai.
                parents[i] = i;

                // Har component mein initially sirf ek node hai.
                size[i] = 1;
            }


            // ------------------------------------------------
            // STEP 2: PRIORITY QUEUE
            // ------------------------------------------------

            // PriorityQueue mein saari possible edges store hongi.
            // Minimum weight wali edge sabse pehle niklegi.
            // Isi wajah se Kruskal's Algorithm implement hoga.

            PriorityQueue<edge> pq = new PriorityQueue<>();


            // ------------------------------------------------
            // STEP 3: GENERATE ALL POSSIBLE EDGES
            // ------------------------------------------------

            // Har point ko baaki sabhi points se connect karke
            // possible edges generate karenge.

            for (int u = 0; u < n; u++) {

                // u+1 se start karne ka reason:
                // Current point ko khud se connect nahi karna.
                // Aur duplicate edges bhi avoid karni hain.
                //
                // Example:
                // u = 0 -> v = 1, 2, 3
                // u = 1 -> v = 2, 3
                // u = 2 -> v = 3

                for (int v = u + 1; v < n; v++) {

                    // Point u ke x aur y coordinates.
                    int x1 = points[u][0];
                    int y1 = points[u][1];

                    // Point v ke x aur y coordinates.
                    int x2 = points[v][0];
                    int y2 = points[v][1];


                    // Manhattan Distance Formula:
                    //
                    // |x1 - x2| + |y1 - y2|
                    //
                    // Ye dono points ke beech edge ka weight hai.
                    int dist = Math.abs(x1 - x2)
                            + Math.abs(y1 - y2);


                    // Ek edge create karke PriorityQueue mein add.
                    //
                    // Triplet ke andar:
                    // u   = Starting node
                    // v   = Ending node
                    // wt  = Edge weight / Distance
                    //
                    // PQ automatically minimum weight wali
                    // edge ko highest priority degi.

                    pq.add(new edge(u, v, dist));
                }
            }


            // ------------------------------------------------
            // STEP 4: KRUSKAL'S ALGORITHM
            // ------------------------------------------------

            // MST ki total cost store karenge.
            int cost = 0;


            // Jab tak PriorityQueue empty nahi hoti,
            // minimum weight wali edge nikalte rahenge.
            while (pq.size() > 0) {

                // Sabse minimum weight wali edge remove karo.
                edge top = pq.remove();

                // Edge ki information extract karo.
                int u = top.u;
                int v = top.v;
                int dist = top.wt;


                // ------------------------------------------------
                // STEP 5: CYCLE DETECTION USING DSU
                // ------------------------------------------------

                // Check karenge ki u aur v ke leaders same hain ya nahi.
                //
                // Agar same hain:
                // Dono already same component mein hain.
                // Inhe connect karne se cycle banegi.
                // Isliye edge reject kar denge.
                //
                // Agar different hain:
                // Dono alag components mein hain.
                // Inhe connect karne se cycle nahi banegi.
                // Isliye edge select karenge.

                if (leader(u) != leader(v)) {

                    // Selected edge ka weight total MST cost mein add.
                    cost += dist;

                    // Dono components ko merge kar do.
                    union(u, v);
                }
            }


            // ------------------------------------------------
            // STEP 6: FINAL ANSWER
            // ------------------------------------------------

            // Jab sabhi points connect ho jayenge,
            // tab minimum total connection cost return karenge.
            return cost;
        }
    }

    static void main(String[] args) {

    }
}
