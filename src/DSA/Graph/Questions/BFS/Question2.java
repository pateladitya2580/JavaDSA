package DSA.Graph.Questions.BFS;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

//LeetCode 841. Keys and Rooms (BFS question)
public class Question2 {

    class Solution {

        // BFS function: Ek room se reachable saare rooms visit karega
        private void bfs(int i, List<List<Integer>> adj, boolean[] visited) {

            // BFS traversal ke liye Queue banayi
            Queue<Integer> q = new LinkedList<>();

            // Starting room ko Queue mein add karo
            q.add(i);

            // Jab tak Queue empty nahi hoti, BFS chalta rahega
            while (q.size() > 0) {

                // Queue ke front se current room nikalo
                int front = q.remove();

                // Current room ki keys check karo
                // Har key kisi doosre room ka number represent karti hai
                for (int ele : adj.get(front)) {

                    // Agar key wala room abhi tak visit nahi hua hai
                    if (visited[ele] == false) {

                        // Room ko visited mark karo
                        // Taaki same room dobara Queue mein add na ho
                        visited[ele] = true;

                        // Us room ko BFS traversal ke liye Queue mein add karo
                        q.add(ele);
                    }
                }
            }

            // BFS complete hone par starting room se reachable
            // saare rooms visit ho chuke honge
        }

        public boolean canVisitAllRooms(List<List<Integer>> adj) {

            // Total rooms ki count
            int n = adj.size();

            // Initially saare rooms unvisited honge (false)
            boolean[] visited = new boolean[n];

            // Starting mein hum Room 0 mein hain
            // Isliye Room 0 ko visited mark kar do
            visited[0] = true;

            // Room 0 se BFS start karo
            // Uski keys use karke reachable rooms visit honge
            bfs(0, adj, visited);

            // Ab check karenge ki saare rooms visit hue ya nahi
            for (boolean ele : visited) {

                // Agar koi bhi room unvisited hai,
                // toh hum us room tak nahi pahunch paaye
                if (ele == false) return false;
            }

            // Agar saare rooms visited hain,
            // toh hum sabhi rooms visit kar sakte hain
            return true;
        }
    }

    static void main(String[] args) {

    }
}
