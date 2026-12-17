package DSA.Graph.Questions.Topological_sort;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/*
Topological sort is applicable on directed acyclic graph

Ordering of all nodes of the graph such that if a and b
are nodes and a->b then in the ordering a will always come
before b.

* Graph Diagram:
 *
 *                           (7)
 *                           ^
 *                          /
 *   (0) ---> (2) ---> (3) ---> (4) ---> (5)
 *     \       |                  \
 *      \      |                   v
 *       v     v                  (6)
 *         (1)
 *
 * Valid Topological Orderings (Series Examples):
 *   1) 0  1  2  3  4  5  6  7
 *   2) 0  2  1  3  4  7  5  6
 *   3) 0  2  3  4  5  6  7  1

 */
public class Topological_sort_by_DFS {

    class Solution {

        // DFS helper function
        private static void dfs(int i, List<List<Integer>> adj,
                                boolean[] vis, List<Integer> ans) {

            // Current node ko visited mark karo
            vis[i] = true;

            // Current node ke saare neighbours check karo
            for (int ele : adj.get(i)) {

                // Agar neighbour abhi tak visit nahi hua
                if (!vis[ele]) {

                    // Neighbour par DFS call lagao
                    dfs(ele, adj, vis, ans);
                }
            }

            // Jab current node ke saare neighbours visit ho jaayein,
            // tab current node ko answer list mein add karo
            // Is process ko DFS Postorder kehte hain
            ans.add(i);
        }

        public static List<Integer> topoSort(int n, List<List<Integer>> adj) {

            // Har node ka visited status maintain karne ke liye
            boolean[] vis = new boolean[n];

            // Topological order store karne ke liye list
            List<Integer> ans = new ArrayList<>();

            // Saare nodes check karo, disconnected components ke liye bhi
            for (int i = 0; i < n; i++) {

                // Agar current node visit nahi hua
                if (!vis[i]) {

                    // Current node se DFS start karo
                    dfs(i, adj, vis, ans);
                }
            }

            // DFS mein nodes postorder mein add hue hain
            // Topological order paane ke liye list reverse karo
            Collections.reverse(ans);

            // Final Topological Sort return karo
            return ans;
        }
    }

    static void main(String[] args) {
        int n = 8; // Nodes 0 se 7 tak (aapke pichhle graph diagram ke hisaab se)
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        // Directed Edges add karna (u -> v)
        adj.get(0).add(2);
        adj.get(0).add(1);
        adj.get(2).add(1);
        adj.get(2).add(3);
        adj.get(3).add(4);
        adj.get(4).add(5);
        adj.get(4).add(6);
        adj.get(4).add(7);

        List<Integer> result = Solution.topoSort(n, adj);
        System.out.println("Topological Sort (DFS): " + result);
    }
}
