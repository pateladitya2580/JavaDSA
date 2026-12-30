package DSA.Graph.Questions.Algorithm.Disjoint_Set_Union;
//LeetCode 684 . Redundant Connection (Cycle detection by DSU )
public class Question2 {

    class Solution {

        // Parent array: Har node ka parent store karega.
        static int[] parents;

        // Size array: Har group ke total nodes ki count store karega.
        static int[] size;

        // LEADER FUNCTION:
        // Kisi node ka ultimate leader (representative) find karta hai.
        int leader(int u) {

            // Base Case:
            // Agar node khud apna parent hai,
            // toh wahi uska ultimate leader hai.
            if (parents[u] == u) return u;

            // Recursive Case:
            // Parent ke through ultimate leader find karo.
            return leader(parents[u]);
        }

        // UNION FUNCTION:
        // Do different groups ko Union by Size se merge karta hai.
        void union(int u, int v) {

            // Dono nodes ke ultimate leaders find karo.
            int a = leader(u);
            int b = leader(v);

            // Agar dono leaders different hain,
            // toh dono nodes alag groups mein hain.
            if (a != b) {

                // CASE 1:
                // Agar Group A ka size Group B se bada hai,
                // toh Group B ko Group A ke under attach karo.
                if (size[a] > size[b]) {

                    // Leader B ka parent Leader A bana do.
                    parents[b] = a;

                    // Group A ka size update karo.
                    size[a] += size[b];

                } else {

                    // CASE 2:
                    // Agar Group B ka size bada ya equal hai,
                    // toh Group A ko Group B ke under attach karo.
                    parents[a] = b;

                    // Group B ka size update karo.
                    size[b] += size[a];
                }
            }
        }

        // MAIN FUNCTION:
        // Redundant edge find karta hai.
        // Redundant edge woh edge hai jo graph mein cycle create karti hai.
        public int[] findRedundantConnection(int[][] edges) {

            // Total edges ki count.
            // Is problem mein nodes ki count bhi n ke equal hai.
            int n = edges.length;

            // Parent aur Size arrays initialize karo.
            parents = new int[n + 1];
            size = new int[n + 1];

            // INITIALIZATION:
            // Initially har node ek separate group hai.
            for (int i = 1; i <= n; i++) {

                // Har node initially khud apna parent hai.
                parents[i] = i;

                // Har individual group ka size 1 hai.
                size[i] = 1;
            }

            // Answer array mein redundant edge store hogi.
            int[] ans = new int[2];

            // Har edge ko one by one process karo.
            for (int[] arr : edges) {

                // Current edge ke dono nodes.
                int u = arr[0];
                int v = arr[1];

                // CYCLE DETECTION:
                // Agar dono nodes ka ultimate leader same hai,
                // toh dono already connected hain.
                // Inhe dobara connect karne se cycle banegi.
                if (leader(u) == leader(v)) {

                    // Current edge redundant edge hai.
                    ans[0] = u;
                    ans[1] = v;

                    // Answer mil gaya, loop stop karo.
                    break;
                }

                else {

                    // Agar dono nodes different groups mein hain,
                    // toh unke groups ko merge kar do.
                    union(u, v);
                }
            }

            // Redundant edge return karo.
            return ans;
        }
    }

    static void main(String[] args) {

    }
}
