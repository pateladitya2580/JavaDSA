package DSA.Graph.Questions.Topological_sort;
import java.util.*;
//Topological sort by BFS (Kahn's Algorithm) very important
public class Topological_sort_by_BFS {
    class Solution {

        public static List<Integer> topoSort(int n, List<List<Integer>> adj) {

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

            // Topological ordering store karne ke liye
            List<Integer> ans = new ArrayList<>();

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

                // Current node ko topological order mein add karo
                ans.add(front);

                // Current node ke saare neighbours check karo
                for (int ele : adj.get(front)) {

                    // Current node remove hone ke baad
                    // neighbour ki indegree decrease karo
                    indegree[ele]--;

                    // Agar neighbour ki indegree 0 ho gayi
                    // toh use Queue mein add karo
                    if (indegree[ele] == 0) {
                        q.add(ele);
                    }
                }
            }

            // Final topological ordering return karo
            return ans;
        }
    }

    static void main(String[] args) {
        int n = 8;

        // Adjacency List create karo
        List<List<Integer>> adj = new ArrayList<>();

        // Har node ke liye empty inner list banao
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        // Directed edges add karo (u -> v)
        adj.get(0).add(2);
        adj.get(0).add(1);

        adj.get(2).add(1);
        adj.get(2).add(3);

        adj.get(3).add(4);

        adj.get(4).add(5);
        adj.get(4).add(6);
        adj.get(4).add(7);

        // Topological Sort using BFS call karo
        List<Integer> result = Solution.topoSort(n, adj);

        System.out.println("Topological Sort (BFS): " + result);
    }
}
    //BFS KA LOGIC
// 1. Sabhi nodes ki Indegree calculate karo
//    Indegree ka matlab hai kisi node par aane wali total incoming edges

// 2. Jin nodes ki Indegree 0 hai, unhe Queue mein add karo
//    Kyunki in nodes ke pehle koi dependency nahi hai

// 3. Queue se front node nikalo
//    Aur us node ko Topological Answer List mein add karo

// 4. Current node ke saare neighbours check karo
//    Aur unki Indegree ko 1 se decrease karo
//    Kyunki current node ki dependency ab remove ho chuki hai

// 5. Agar kisi neighbour ki Indegree 0 ho jaati hai
//    Toh us neighbour ko Queue mein add karo
//    Kyunki ab uski saari dependencies complete ho chuki hain

// 6. Jab tak Queue empty nahi hoti, ye process repeat karo
//    Is tarah saare possible nodes process ho jayenge