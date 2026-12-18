package DSA.Graph.Questions.Cycle_detection_Directed_Graph.Question;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

//LeetCode 207 .Course Schedule
public class Question1 {

    class Solution {

        // pre means edges ka array
        public boolean canFinish(int n, int[][] pre) {

            // Step 1: Adjacency List banao
            List<List<Integer>> adj = new ArrayList<>();

            // Har course ke liye empty list banao
            for (int i = 0; i < n; i++) {
                adj.add(new ArrayList<>());
            }

            // Step 2: Directed Graph banao
            for (int i = 0; i < pre.length; i++) {

                int a = pre[i][0], b = pre[i][1];

                // b -> a
                // Matlab course 'a' karne se pehle course 'b' complete karna hoga
                adj.get(b).add(a);
            }

            // Step 3: Har node ki incoming edges count karne ke liye
            int[] indegree = new int[n];

            // Sabhi nodes ki indegree calculate karo
            for (int i = 0; i < adj.size(); i++) {

                // Current node ke saare neighbours check karo
                for (int ele : adj.get(i)) {

                    // Neighbour ki indegree increase karo
                    indegree[ele]++;
                }
            }

            // BFS ke liye Queue banao
            Queue<Integer> q = new LinkedList<>();

            // Step 4: Jinki indegree 0 hai unhe Queue mein add karo
            for (int i = 0; i < n; i++) {

                if (indegree[i] == 0) {

                    // Jis course ki koi prerequisite nahi hai
                    // Use directly complete kar sakte hain
                    q.add(i);
                }
            }

            // Kitne courses successfully complete hue
            int count = 0;

            // Step 5: BFS using Kahn's Algorithm
            while (q.size() > 0) {

                // Queue se front course nikalo
                int front = q.remove();

                // Ek course successfully complete ho gaya
                count++;

                // Current course ke saare dependent courses check karo
                for (int ele : adj.get(front)) {

                    // Current course complete hone ke baad
                    // Neighbour ki remaining prerequisites decrease karo
                    indegree[ele]--;

                    // Agar ab koi prerequisite pending nahi hai
                    // Toh neighbour course ko Queue mein add karo
                    if (indegree[ele] == 0) {
                        q.add(ele);
                    }
                }
            }

            // Step 6: Check karo kya saare courses complete hue

            // Agar count == n hai toh saare courses complete ho gaye
            // Matlab graph mein cycle nahi hai
            if (count == n)
                return true;

                // Agar count != n hai toh cycle present hai
                // Isliye saare courses complete nahi ho sakte
            else
                return false;
        }
    }

    static void main(String[] args) {

    }
}
