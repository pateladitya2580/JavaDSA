package DSA.Graph.Questions.Cycle_Detection;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

//LeetCode 785. Is Graph Bipartite?
/*
When we can color each node of the graph with either red or blue
and adjacent nodes must have different color;

Any acyclic graph is always Bipartite;
Any cyclic graph with even cyclic length is Bipartite;

 */
public class Is_graph_Bipartite {

    class Solution {

        // Final answer store karne ke liye
        static boolean ans;

        private void bfs(int i, int[][] adj, int[] visited) {

            Queue<Integer> q = new LinkedList<>();

            // Starting node ko Blue color (0) assign karo
            // 0 -> Blue, 1 -> Red, -1 -> Not Visited
            visited[i] = 0;

            // Starting node ko Queue mein add karo
            q.add(i);

            // Jab tak Queue empty nahi hoti, BFS chalao
            while (q.size() > 0) {

                // Queue se front node nikalo
                int front = q.remove();

                // Current node ka color store karo
                int color = visited[front];

                // Current node ke saare neighbours check karo
                for (int ele : adj[front]) {

                    // Agar neighbour aur current node ka color same hai
                    // Toh graph Bipartite nahi hai
                    if (visited[ele] == visited[front]) {
                        ans = false;
                    }

                    // Agar neighbour abhi tak visited nahi hua
                    if (visited[ele] == -1) {

                        // Neighbour ko opposite color assign karo
                        // 0 ka opposite 1 aur 1 ka opposite 0
                        visited[ele] = 1 - color;

                        // Neighbour ko Queue mein add karo
                        q.add(ele);
                    }
                }
            }
        }

        public boolean isBipartite(int[][] adj) {

            // Initially maan lo ki graph Bipartite hai
            ans = true;

            // Graph mein total nodes ki sankhya
            int n = adj.length;

            // Har node ka color store karne ke liye array
            int[] visited = new int[n];

            // Initially sabhi nodes ko unvisited (-1) mark karo
            Arrays.fill(visited, -1);

            // Saare nodes check karo, taaki disconnected components bhi cover hon
            for (int i = 0; i < n; i++) {

                // Agar current node unvisited hai
                if (visited[i] == -1) {

                    // Is component se BFS start karo
                    bfs(i, adj, visited);
                }
            }

            // Final answer return karo
            return ans;
        }
    }

    static void main(String[] args) {

    }
}
