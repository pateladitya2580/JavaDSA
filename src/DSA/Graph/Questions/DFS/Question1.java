package DSA.Graph.Questions.DFS;
//LeetCode 547. Number of Provinces
public class Question1 {
    class Solution {

        private void dfs(int i, boolean[] vis, int[][] adj) {

            int n = adj.length;

            // Current node ko visited mark kar do
            vis[i] = true;

            // Current node ke saare possible neighbours check karo
            for (int j = 0; j < n; j++) {

                // Check karo:
                // 1. Kya current node i, node j se connected hai?
                // 2. Kya node j abhi tak visit nahi hua?
                if (adj[i][j] == 1 && vis[j] == false) {

                    // Connected aur unvisited neighbour par DFS lagao
                    dfs(j, vis, adj);
                }
            }

            // Explicit base case nahi hai.
            // Jab koi unvisited connected neighbour nahi milega,
            // toh loop complete hoga aur DFS function return ho jayega.
        }

        public int findCircleNum(int[][] adj) {

            int n = adj.length;

            // Total provinces count karne ke liye
            int count = 0;

            // Har node ka visited status maintain karne ke liye
            boolean[] vis = new boolean[n];

            // Har node ko check karo
            for (int i = 0; i < n; i++) {

                // Agar current node already visited nahi hai
                if (vis[i] == false) {

                    // Ek naye unvisited component/province se DFS start karo
                    dfs(i, vis, adj);

                    // Ek complete province traverse ho gaya
                    count++;
                }
            }

            // Total provinces return karo
            return count;
        }
    }
    static void main(String[] args) {

    }
}
// 1. i ek node ko represent karta hai.

// 2. Adjacency matrix mein i us node ki row select karta hai.

// 3. j us selected row ke saare columns traverse karta hai.

// 4. Isse pata chalta hai ki current node i kin-kin nodes se connected hai.