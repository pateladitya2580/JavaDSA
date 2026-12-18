package DSA.Graph.Questions.Cycle_detection_Directed_Graph.Question;
import java.util.*;

//LeetCode 802 Find eventual safe states
public class Question2 {
    class Solution {

        public List<Integer> eventualSafeNodes(int[][] graph) {

            int n = graph.length;

            // Step 1: Reverse Graph banao
            List<List<Integer>> adj = new ArrayList<>();

            for (int i = 0; i < n; i++) {
                adj.add(new ArrayList<>());
            }

            for (int i = 0; i < graph.length; i++) {

                for (int ele : graph[i]) {

                    // Original graph mein edge i -> ele hai
                    // Reverse graph mein edge ele -> i hoga
                    adj.get(ele).add(i);
                }
            }

            List<Integer> list = new ArrayList<>();

            // Step 2: Indegree array banao
            int[] indegree = new int[n];

            // Reverse graph ki indegree calculate karo
            for (int i = 0; i < n; i++) {

                for (int ele : adj.get(i)) {

                    indegree[ele]++;
                }
            }

            // Step 3: Queue banao
            Queue<Integer> q = new LinkedList<>();

            // Jinki indegree 0 hai unhe Queue mein add karo
            // Ye original graph ke Terminal Nodes hain
            for (int i = 0; i < n; i++) {

                if (indegree[i] == 0) {
                    q.add(i);
                }
            }

            // Step 4: BFS using Kahn's Algorithm
            while (!q.isEmpty()) {

                // Queue se front node nikalo
                int front = q.remove();

                // Current node ek Safe Node hai
                list.add(front);

                // Current node ke saare neighbours check karo
                for (int ele : adj.get(front)) {

                    // Neighbour ki indegree decrease karo
                    indegree[ele]--;

                    // Agar indegree 0 ho gayi
                    // Toh neighbour ko Queue mein add karo
                    if (indegree[ele] == 0) {
                        q.add(ele);
                    }
                }
            }

            // Step 5: Safe Nodes ko ascending order mein sort karo
            Collections.sort(list);

            return list;
        }
    }

    static void main(String[] args) {

    }
}
// kabhi bhi aesa question aye find all nodes which are not part of a cycle
//to hamesa ham sab se phele graph ko reverse karenge phir kahn's algorithm
//lagaye ge