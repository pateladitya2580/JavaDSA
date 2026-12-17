package DSA.Graph.Questions.Cycle_Detection;

import java.util.List;
import java.util.*;
public class cycle_by_bfs {

    static class Solution {

        // Node aur uske parent ko ek saath store karne ke liye Pair class
        static class Pair {
            int node;
            int parent;

            Pair(int node, int parent) {
                this.node = node;
                this.parent = parent;
            }
        }

        private boolean bfsCheckCycle(int startNode, List<List<Integer>> adj, boolean[] visited) {

            // BFS traversal ke liye Queue banayi
            Queue<Pair> queue = new LinkedList<>();

            // Starting node ko visited mark karo
            visited[startNode] = true;

            // Starting node ka koi parent nahi hai, isliye parent = -1
            queue.add(new Pair(startNode, -1));

            // Jab tak Queue empty nahi hoti, BFS chalta rahega
            while (!queue.isEmpty()) {

                // Queue se current node aur uska parent nikalo
                Pair current = queue.poll();

                int node = current.node;
                int parent = current.parent;

                // Current node ke saare neighbours traverse karo
                for (int neighbor : adj.get(node)) {

                    // Agar neighbour abhi tak visited nahi hua hai
                    if (visited[neighbor] == false) {

                        // Neighbour ko visited mark karo
                        visited[neighbor] = true;

                        // Neighbour ko Queue mein add karo
                        // Current node, neighbour ka parent banega
                        queue.add(new Pair(neighbor, node));
                    }

                    // Agar neighbour pehle se visited hai
                    // Aur woh current node ka parent bhi nahi hai
                    else if (visited[neighbor]== true && neighbor != parent) {

                        // Toh graph mein cycle present hai
                        return true;
                    }
                }
            }

            // Agar poora BFS traverse karne ke baad cycle nahi mili
            return false;
        }

        public boolean isCycle(int V, List<List<Integer>> adj) {

            // Har node ka visited status maintain karne ke liye
            boolean[] visited = new boolean[V];

            // Graph ke saare nodes check karo
            // Kyunki graph disconnected bhi ho sakta hai
            for (int i = 0; i < V; i++) {

                // Agar current node abhi visited nahi hua
                if (!visited[i]) {

                    // Unvisited component se BFS start karo
                    if (bfsCheckCycle(i, adj, visited)) {

                        // Kisi bhi component mein cycle mil gayi
                        return true;
                    }
                }
            }

            // Agar kisi bhi component mein cycle nahi mili
            return false;
        }
    }
    static void main(String[] args) {
        int V = 7; // Total 7 nodes: 0 se 6 tak

        // Adjacency List create karo
        List<List<Integer>> adj = new ArrayList<>();

        // Har node ke liye initially empty neighbour list banao
        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }

        // Undirected graph mein edge add karne ke liye
        // Dono directions mein connection add karna padta hai

        // Node 0 aur Node 1 ke beech edge
        adj.get(0).add(1);
        adj.get(1).add(0);

        // Node 1 aur Node 2 ke beech edge
        adj.get(1).add(2);
        adj.get(2).add(1);

        // Node 2 aur Node 3 ke beech edge
        adj.get(2).add(3);
        adj.get(3).add(2);

        // Node 2 aur Node 4 ke beech edge
        adj.get(2).add(4);
        adj.get(4).add(2);

        // Node 3 aur Node 4 ke beech edge
        adj.get(3).add(4);
        adj.get(4).add(3);

        // Node 3 aur Node 5 ke beech edge
        adj.get(3).add(5);
        adj.get(5).add(3);

        // Node 5 aur Node 6 ke beech edge
        adj.get(5).add(6);
        adj.get(6).add(5);

        // Solution class ka object banao
        Solution sol = new Solution();

        // Cycle detection ka result print karo
        System.out.println("Cycle present: " + sol.isCycle(V, adj));

    }
}
