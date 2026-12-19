package DSA.Graph.Questions.Cycle_detection_Directed_Graph;
import java.util.*;//LeetCode 207
public class Cycle_detection_by_DFS_directed_graph {

    class Solution {
        // true = No cycle
        // false = Cycle present
        static boolean ans;
        public void dfs(int i, List<List<Integer>> adj,
                        boolean[] vis, boolean[] path) {
            // Current node ko visited mark karo
            vis[i] = true;

            // Current node ko current DFS recursion path mein add karo
            path[i] = true;

            // Current node ke saare neighbours check karo
            for (int ele : adj.get(i)) {

                // Agar neighbour already current recursion path mein hai
                // Toh directed graph mein cycle present hai
                if (path[ele] == true) {

                    // Cycle milne par ans false kar do
                    ans = false;

                    // Current DFS call se bahar aa jao
                    return;
                }

                // Agar neighbour pehle kabhi visit nahi hua
                // Toh us neighbour par DFS call lagao
                if (vis[ele] == false) {
                    dfs(ele, adj, vis, path);
                }
            }

            // Current node ke saare neighbours check ho gaye
            // Isliye current node ko recursion path se remove karo
            path[i] = false;
        }

        public boolean canFinish(int n, int[][] pre) {

            // Initially assume karo ki graph mein cycle nahi hai
            ans = true;

            // Graph ki adjacency list banao
            List<List<Integer>> adj = new ArrayList<>();

            // Har node ke liye empty adjacency list initialize karo
            for (int i = 0; i < n; i++) {
                adj.add(new ArrayList<>());
            }

            // Prerequisite pairs ko directed edges mein convert karo
            for (int i = 0; i < pre.length; i++) {

                // [a, b] ka matlab b -> a edge hai
                int a = pre[i][0], b = pre[i][1];

                // b se a ki taraf directed edge add karo
                adj.get(b).add(a);
            }

            // Visited array: node pehle visit hua hai ya nahi
            boolean[] vis = new boolean[n];

            // Path array: node current DFS recursion path mein hai ya nahi
            boolean[] path = new boolean[n];

            // Har node check karo taaki disconnected components bhi cover ho sakein
            for (int i = 0; i < n; i++) {

                // Agar current node pehle visit nahi hua
                if (vis[i] == false) {

                    // Current node se DFS start karo
                    dfs(i, adj, vis, path);
                }
            }

            // true = Saare courses complete ho sakte hain
            // false = Cycle present hai, courses complete nahi ho sakte
            return ans;
        }
    }

    static void main(String[] args) {

    }
}

/*
 * DIRECTED GRAPH MEIN DFS SE CYCLE DETECTION - APPROACH
 *
 * Basic Logic:
 * Agar DFS traversal ke dauraan koi aisa node dobara milta hai
 * jo current recursion path mein already present hai,
 * toh directed graph mein cycle exist karti hai.
 *
 * 1. Do arrays maintain karo:
 *    vis[]  -> Node pehle kabhi visit hua hai ya nahi.
 *    path[] -> Node current DFS recursion path mein hai ya nahi.
 *
 * 2. Current node ko visited mark karo.
 *
 * 3. Current node ko current recursion path mein mark karo.
 *
 * 4. Current node ke saare neighbours check karo.
 *
 * 5. Agar neighbour path[] mein already true hai,
 *    toh cycle mil gayi.
 *
 * 6. Agar neighbour visited nahi hai,
 *    toh us par DFS call lagao.
 *
 * 7. Agar recursive DFS call cycle return kare,
 *    toh true ko parent DFS calls tak propagate karo.
 *
 * 8. Saare neighbours check hone ke baad
 *    current node ko recursion path se remove karo.
 *
 * 9. Agar kisi bhi component mein cycle nahi mili,
 *    toh graph mein cycle present nahi hai.
 *
 * IMPORTANT:
 * vis[] = Node kabhi visit hua hai?
 * path[] = Node abhi current DFS chain mein hai?
 *
 * Cycle condition:
 * path[neighbor] == true
 */
