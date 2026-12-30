package DSA.Graph.Questions.Algorithm.Disjoint_Set_Union;
//No. of connected components by DSU
public class Question1 {

    class Solution {

        // Parent array:
        // Har node ka parent store karega.
        static int[] parent;

        // Size array:
        // Har group ke leader ke under total nodes ki count store karega.
        static int[] size;

        // FIND FUNCTION:
        // Kisi node ka ultimate leader find karta hai.
        public int find(int a) {

            // Agar node khud apna parent hai,
            // toh wahi uska ultimate leader hai.
            if (parent[a] == a) return a;

            // Recursive call se ultimate leader find karo.
            // Path Compression:
            // Parent ko directly ultimate leader bana do.
            return parent[a] = find(parent[a]);
        }

        // UNION FUNCTION:
        // Union by Size technique se do groups merge karta hai.
        public void union(int a, int b) {

            // Dono nodes ke ultimate leaders find karo.
            int leaderA = find(a);
            int leaderB = find(b);

            // Agar dono ka leader same hai,
            // toh dono already same group mein hain.
            if (leaderA != leaderB) {

                // CASE 1:
                // Agar Group A ka size Group B se bada hai,
                // toh chhote Group B ko bade Group A ke under attach karo.
                if (size[leaderA] > size[leaderB]) {

                    // Leader B ka parent Leader A bana do.
                    parent[leaderB] = leaderA;

                    // Group A ka size update karo.
                    size[leaderA] += size[leaderB];

                } else {

                    // CASE 2:
                    // Agar Group B ka size bada ya equal hai,
                    // toh Group A ko Group B ke under attach karo.
                    parent[leaderA] = leaderB;

                    // Group B ka size update karo.
                    size[leaderB] += size[leaderA];
                }
            }
        }

        // MAIN FUNCTION:
        // Total number of provinces find karta hai.
        public int findCircleNum(int[][] isConnected) {

            // Total cities ki count.
            int n = isConnected.length;

            // Parent aur Size arrays initialize karo.
            // n+1 because DSU mein 1-based indexing use kar rahe hain.
            parent = new int[n + 1];
            size = new int[n + 1];

            // INITIALIZATION:
            // Initially har city ek separate group hai.
            for (int i = 1; i <= n; i++) {

                // Har node initially khud apna parent hai.
                parent[i] = i;

                // Har individual group ka initial size 1 hai.
                size[i] = 1;
            }

            // GRAPH TRAVERSAL:
            // Adjacency matrix ke through connected cities check karo.
            for (int i = 0; i < n; i++) {

                for (int j = 0; j < n; j++) {

                    // Self connection skip karo.
                    if (i == j) continue;

                    // Agar dono cities connected hain,
                    // toh unke groups ko merge karo.
                    //
                    // Matrix 0-based hai,
                    // DSU 1-based indexing use kar raha hai.
                    if (isConnected[i][j] == 1) {
                        union(i + 1, j + 1);
                    }
                }
            }

            // PROVINCE COUNTING:
            // Har separate group ka ek ultimate leader hota hai.
            int count = 0;

            for (int i = 1; i <= n; i++) {

                // Agar node khud apna parent hai,
                // toh ye ek separate province ka leader hai.
                if (parent[i] == i) {
                    count++;
                }
            }

            // Total provinces return karo.
            return count;
        }
    }

    static void main(String[] args) {

    }
}
