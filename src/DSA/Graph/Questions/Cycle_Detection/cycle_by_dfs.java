package DSA.Graph.Questions.Cycle_Detection;
import java.util.*;
public class cycle_by_dfs {
    static class Solution {

        private boolean dfs(int node, int parent, List<List<Integer>> adj, boolean[] visited) {

            // Current node ko visited mark karo
            visited[node] = true;

            // Current node ke saare neighbours check karo
            for (int neighbor : adj.get(node)) {

                // Agar neighbour abhi tak visited nahi hua
                if (!visited[neighbor]) {

                    // Current node, neighbour ka parent banega
                    // Neighbour par DFS lagao
                    if (dfs(neighbor, node, adj, visited)) {
                        return true;
                    }
                }

                // Agar neighbour already visited hai
                // Aur woh current node ka parent nahi hai
                else if (neighbor != parent) {

                    // Cycle present hai
                    return true;
                }
            }

            // Koi cycle nahi mili
            return false;
        }

        public boolean isCycle(int V, List<List<Integer>> adj) {

            // Har node ka visited status maintain karne ke liye
            boolean[] visited = new boolean[V];

            // Disconnected components ko check karo
            for (int i = 0; i < V; i++) {

                // Agar current node visited nahi hai
                if (!visited[i]) {

                    // Unvisited component se DFS start karo
                    // Starting node ka parent -1 hoga
                    if (dfs(i, -1, adj, visited)) {
                        return true;
                    }
                }
            }

            // Kisi bhi component mein cycle nahi mili
            return false;
        }
    }
    static void main() {
        int V = 5;

        List<List<Integer>> adj = new ArrayList<>();

        // Har vertex ke liye empty adjacency list
        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }

        // Undirected edges add karo
        adj.get(0).add(1);
        adj.get(1).add(0);

        adj.get(1).add(2);
        adj.get(2).add(1);

        adj.get(2).add(3);
        adj.get(3).add(2);

        adj.get(3).add(1);
        adj.get(1).add(3);

        adj.get(3).add(4);
        adj.get(4).add(3);

        Solution obj = new Solution();

        System.out.println(obj.isCycle(V, adj));
    }
}
// 1. Current node ke saare neighbours ko ek-ek karke check karo

// 2. Agar koi unvisited neighbour milta hai,
//    toh us neighbour par DFS call lagao

// 3. Agar recursive DFS call true return karti hai,
//    iska matlab cycle mil gayi hai
//    Isliye true ko aage return karke recursion stop kar do

// 4. Agar current node ke saare neighbours check ho gaye
//    aur kahin bhi cycle nahi mili,
//    toh false return karo