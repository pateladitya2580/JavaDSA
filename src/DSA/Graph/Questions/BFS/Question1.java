package DSA.Graph.Questions.BFS;

import java.util.LinkedList;
import java.util.Queue;

//LeetCode 547. Number of Provinces (BFS) question
public class Question1 {

    class Solution {

        // BFS function: Ek connected component ke saare nodes ko visit karega
        private void bfs(int i, boolean[] vis, int[][] adj) {

            int n = adj.length;

            // Starting node ko visited mark kar do
            vis[i] = true;

            // BFS ke liye Queue use karenge (FIFO - First In First Out)
            Queue<Integer> q = new LinkedList<>();

            // Starting node ko Queue mein add karo
            q.add(i);

            // Jab tak Queue empty nahi hoti, BFS continue rahega
            while (q.size() > 0) {

                // Queue ke front se node nikalo
                int front = q.remove();

                // Current node ke saare possible neighbours check karo
                for (int j = 0; j < n; j++) {

                    // Check karo:
                    // 1. Kya current node (front) ka connection node j se hai?
                    // 2. Kya node j abhi tak visit nahi hua hai?
                    if (adj[front][j] == 1 && vis[j] == false) {

                        // Neighbour node ko Queue mein add karo
                        q.add(j);

                        // Node ko visited mark karo
                        // Taaki same node dobara Queue mein add na ho
                        vis[j] = true;
                    }
                }
            }

            // BFS complete hone ka matlab:
            // Starting node se connected saare nodes visit ho chuke hain
        }

        public int findCircleNum(int[][] adj) {

            int n = adj.length;

            // Total connected components (Provinces) count karenge
            int count = 0;

            // Initially saare nodes unvisited honge
            boolean[] vis = new boolean[n];

            // Har node ko check karenge
            for (int i = 0; i < n; i++) {

                // Agar current node already visited nahi hai,
                // toh ek naya connected component mila hai
                if (vis[i] == false) {

                    // Is node se BFS start karo
                    // Ye BFS current component ke saare connected nodes visit karega
                    bfs(i, vis, adj);

                    // Ek complete province traverse ho gaya
                    // Isliye count increase kar do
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
