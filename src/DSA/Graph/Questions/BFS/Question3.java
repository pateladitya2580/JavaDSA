package DSA.Graph.Questions.BFS;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

//LeetCode 1971. Find if Path Exists in Graph
public class Question3 {

    class Solution {

        // BFS function: Starting node se reachable saare nodes visit karega
        private void bfs(int start, List<List<Integer>> adj, boolean[] visited) {

            // BFS traversal ke liye Queue banayi
            Queue<Integer> q = new LinkedList<>();

            // Starting node ko Queue mein add kiya
            q.add(start);

            // Jab tak Queue empty nahi hoti, BFS chalta rahega
            while (q.size() > 0) {

                // Queue ke front se current node nikalo
                int front = q.remove();

                // Current node ke saare neighbours check karo
                for (int ele : adj.get(front)) {

                    // Check karo ki neighbour pehle visit hua hai ya nahi
                    if (visited[ele] == false) {

                        // Neighbour ko Queue mein add karo
                        q.add(ele);

                        // Neighbour ko visited mark karo
                        // Taaki same node dobara Queue mein add na ho
                        visited[ele] = true;
                    }
                }
            }

            // BFS complete hone par start node se reachable
            // saare nodes visit ho chuke honge
        }

        public boolean validPath(int n, int[][] edges, int start, int end) {

            // Agar starting aur destination node same hain,
            // toh path already exist karta hai
            if (start == end) return true;

            // Graph ko represent karne ke liye Adjacency List banayi
            List<List<Integer>> adj = new ArrayList<>();

            // Har node ke liye initially ek empty list banayenge
            for (int i = 0; i < n; i++) {

                List<Integer> list = new ArrayList<>();

                // Empty list ko adjacency list mein add karo
                adj.add(list);
            }

            // Edges array se graph ke connections create karenge
            for (int i = 0; i < edges.length; i++) {

                // Current edge ke dono connected nodes nikalo
                int a = edges[i][0], b = edges[i][1];

                // Node a ki adjacency list mein node b add karo
                adj.get(a).add(b);

                // Node b ki adjacency list mein node a add karo
                // Kyunki graph UNDIRECTED hai (dono taraf connection hai)
                adj.get(b).add(a);
            }

            // Initially saare nodes unvisited honge (false)
            boolean[] visited = new boolean[n];

            // Starting node ko visited mark karo
            visited[start] = true;

            // Starting node se BFS traversal start karo
            bfs(start, adj, visited);

            // Check karo ki destination node visit hua ya nahi
            // Visited hai toh valid path exist karta hai
            return visited[end];
        }
    }


    static void main(String[] args) {

    }
}
