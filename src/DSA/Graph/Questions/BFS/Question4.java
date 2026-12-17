package DSA.Graph.Questions.BFS;

import java.util.LinkedList;
import java.util.Queue;

//LeetCode 200 . Number of islands(BFS)
public class Question4 {

    class Solution {

        // Pair class: Grid ke ek cell ki Row aur Column store karne ke liye
        public class pair {
            int row;
            int col;

            pair(int row, int col) {
                this.row = row;
                this.col = col;
            }
        }

        // BFS function: Ek island ke saare connected land cells visit karega
        private void bfs(int i, int j, char[][] grid, boolean[][] visited) {

            // Grid ki total rows aur columns
            int m = grid.length, n = grid[0].length;

            // BFS traversal ke liye Queue banayi
            // Queue mein Pair object store honge (row, col)
            Queue<pair> q = new LinkedList<>();

            // Starting cell ko Queue mein add karo
            q.add(new pair(i, j));

            // Starting cell ko visited mark karo
            // Taaki ye cell dobara Queue mein add na ho
            visited[i][j] = true;

            // Jab tak Queue empty nahi hoti, BFS continue rahega
            while (q.size() > 0) {

                // Queue ke front se current cell nikalo
                pair front = q.remove();

                // Current cell ki row aur column nikalo
                int row = front.row;
                int col = front.col;

                // TOP -> row-1, col
                // Check karo ki top direction mein cell exist karta hai ya nahi
                if (row > 0) {

                    // Agar top wala cell unvisited hai aur land ('1') hai
                    if (visited[row-1][col] == false &&
                            grid[row-1][col] == '1') {

                        // Top wale cell ko Queue mein add karo
                        q.add(new pair(row-1, col));

                        // Us cell ko visited mark karo
                        visited[row-1][col] = true;
                    }
                }

                // DOWN -> row+1, col
                // Check karo ki down direction mein cell exist karta hai ya nahi
                if (row+1 < m) {

                    // Agar down wala cell unvisited hai aur land hai
                    if (visited[row+1][col] == false &&
                            grid[row+1][col] == '1') {

                        // Down wale cell ko Queue mein add karo
                        q.add(new pair(row+1, col));

                        // Us cell ko visited mark karo
                        visited[row+1][col] = true;
                    }
                }

                // LEFT -> row, col-1
                // Check karo ki left direction mein cell exist karta hai ya nahi
                if (col > 0) {

                    // Agar left wala cell unvisited hai aur land hai
                    if (visited[row][col-1] == false &&
                            grid[row][col-1] == '1') {

                        // Left wale cell ko Queue mein add karo
                        q.add(new pair(row, col-1));

                        // Us cell ko visited mark karo
                        visited[row][col-1] = true;
                    }
                }

                // RIGHT -> row, col+1
                // Check karo ki right direction mein cell exist karta hai ya nahi
                if (col+1 < n) {

                    // Agar right wala cell unvisited hai aur land hai
                    if (visited[row][col+1] == false &&
                            grid[row][col+1] == '1') {

                        // Right wale cell ko Queue mein add karo
                        q.add(new pair(row, col+1));

                        // Us cell ko visited mark karo
                        visited[row][col+1] = true;
                    }
                }
            }

            // BFS complete hone ka matlab:
            // Starting cell se connected saare land cells visit ho chuke hain
        }

        public int numIslands(char[][] grid) {

            // Grid ki total rows aur columns
            int m = grid.length, n = grid[0].length;

            // Visited array: Har cell track karega ki visit hua hai ya nahi
            // Initially saare cells false (unvisited) honge
            boolean[][] visited = new boolean[m][n];

            // Total islands count karne ke liye
            int count = 0;

            // Grid ke har row ko traverse karenge
            for (int i = 0; i < m; i++) {

                // Current row ke har column ko traverse karenge
                for (int j = 0; j < n; j++) {

                    // Check karo:
                    // 1. Current cell land ('1') hona chahiye
                    // 2. Current cell pehle visit nahi hua hona chahiye
                    if (grid[i][j] == '1' && visited[i][j] == false) {

                        // Ek naya island mila
                        // BFS is island ke saare connected land cells visit karega
                        bfs(i, j, grid, visited);

                        // Ek complete island traverse ho gaya
                        // Isliye island count increase karo
                        count++;
                    }
                }
            }

            // Total islands return karo
            return count;
        }
    }

    static void main(String[] args) {

    }
}
