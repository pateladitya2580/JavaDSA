package DSA.Graph.Questions.Cycle_detection_Directed_Graph;
//Cycle dection directed graph by bfs(kahn's algorithm)
import java.util.*;
public class Cycle_dection_directed_by_bfs {

    static class Solution {

        public static boolean isCyclic(int n, List<List<Integer>> adj) {

            // Har node ki incoming edges count karne ke liye
            int[] indegree = new int[n];

            // Step 1: Sabhi nodes ki indegree calculate karo
            for (int i = 0; i < n; i++) {

                // Current node ke saare neighbours check karo
                for (int ele : adj.get(i)) {

                    // Neighbour ki indegree increase karo
                    indegree[ele]++;
                }
            }

            // BFS ke liye Queue banao
            Queue<Integer> q = new LinkedList<>();

            // Kitne nodes process hue hain unka count
            int count = 0;

            // Step 2: Jinki indegree 0 hai, unhe Queue mein add karo
            for (int i = 0; i < n; i++) {

                if (indegree[i] == 0) {
                    q.add(i);
                }
            }

            // Step 3: BFS start karo
            while (!q.isEmpty()) {

                // Queue se front node nikalo
                int front = q.remove();

                // Ek node successfully process ho gaya
                count++;

                // Current node ke saare neighbours check karo
                for (int ele : adj.get(front)) {

                    // Neighbour ki indegree decrease karo
                    indegree[ele]--;

                    // Agar neighbour ki indegree 0 ho gayi
                    // Toh use Queue mein add karo
                    if (indegree[ele] == 0) {
                        q.add(ele);
                    }
                }
            }

            // Agar saare nodes process nahi hue
            // Toh graph mein cycle present hai
            return count != n;
        }
    }
    static void main(String[] args) {
        int n = 5;

        // Adjacency List
        List<List<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        // Directed edges
        adj.get(0).add(1);
        adj.get(1).add(2);
        adj.get(2).add(3);
        adj.get(3).add(1);
        adj.get(3).add(4);

        // Cycle Detection
        boolean result = Solution.isCyclic(n, adj);

        System.out.println("Cycle Present: " + result);
    }
}
  /*
                 0
                 |
                 v
                 1 ---------> 2
                 ^            |
                 |            |
                 |            v
                 3 <-----------

                 3 ----------> 4

            Cycle: 1 -> 2 -> 3 -> 1

            Directed Edges:
            0 -> 1
            1 -> 2
            2 -> 3
            3 -> 1
            3 -> 4
        */
// Basic Concept: Cycle Detection in Directed Graph using BFS (Kahn's Algorithm)

// 1. Har node ki indegree calculate karo
//    Indegree = Kisi node par aane wali total incoming edges.

// 2. Jinki indegree 0 hai, unhe Queue mein add karo
//    Kyunki un nodes par koi incoming edge nahi hai.

// 3. Queue se node nikalo aur count++ karo
//    Count batata hai ki ab tak kitne nodes process ho chuke hain.

// 4. Us node ke saare neighbours ki indegree decrease karo
//    Kyunki current node process ho chuka hai,
//    isliye uski outgoing edges remove hone jaisi treat hongi.

// 5. Agar kisi neighbour ki indegree 0 ho jaaye,
//    toh us neighbour ko Queue mein add karo.

// 6. Queue empty hone tak ye process repeat karo.
//    Jab Queue empty hogi, BFS complete ho jayega.


// Cycle Detection:

// Agar count == V hai:
// Matlab saare vertices process ho gaye.
// Isliye Directed Graph mein Cycle nahi hai.

// Agar count != V hai:
// Matlab kuch vertices process nahi ho paaye.
// Isliye Directed Graph mein Cycle present hai.

// V = Total number of vertices (nodes).