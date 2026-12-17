package DSA.Graph.Questions.DFS;
import java.util.List;
//LeetCode 841 . Keys and rooms
public class Question3 {
    class Solution {

        private void dfs(int i, List<List<Integer>> adj, boolean[] visited) {

            // Current room ko visited mark kar do
            visited[i] = true;

            // Current room i ki saari available keys traverse karo
            // adj.get(i) se room i ki keys ki list milegi
            for (int ele : adj.get(i)) {

                // Check karo ki jis room ki key mili hai,
                // kya woh room abhi tak visited nahi hua?
                if (!visited[ele]) {

                    // Unvisited room mein jaakar DFS lagao
                    dfs(ele, adj, visited);
                }
            }

            // Jab current room ki saari keys check ho jayengi,
            // toh DFS function return ho jayega.
        }

        public boolean canVisitAllRooms(List<List<Integer>> adj) {

            // Total rooms ki sankhya
            int n = adj.size();

            // Har room ka visited status maintain karne ke liye
            boolean[] visited = new boolean[n];

            // Initially sirf Room 0 se start kar sakte hain
            visited[0] = true;

            // Room 0 se DFS start karo
            // DFS un sabhi rooms ko visit karega jinki keys available hain
            dfs(0, adj, visited);

            // Check karo ki saare rooms visit hue hain ya nahi
            for (boolean ele : visited) {

                // Agar koi bhi room unvisited reh gaya,
                // toh saare rooms visit nahi kar sakte
                if (ele == false) return false;
            }

            // Agar saare rooms visited hain,
            // toh true return karo
            return true;
        }
    }
    static void main(String[] args) {

    }
}
