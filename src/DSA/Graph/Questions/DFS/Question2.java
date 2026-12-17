package DSA.Graph.Questions.DFS;
//LeetCode 200. Number of Islands
public class Question2 {

    class Solution {

        private void dfs(int i, int j, char[][] grid, boolean[][] visited) {

            int m = grid.length, n = grid[0].length;

            // Current cell ko visited mark kar do
            visited[i][j] = true;

            // 1. UP direction check karo
            // i-1 se ek row upar jayenge, column j same rahega.
            // Check karo ki row boundary ke andar hai,
            // cell land ('1') hai aur abhi visited nahi hai.
            if (i - 1 >= 0 && grid[i - 1][j] == '1'
                    && visited[i - 1][j] == false) {

                // Upar wale connected land cell par DFS lagao
                dfs(i - 1, j, grid, visited);
            }

            // 2. DOWN direction check karo
            // i+1 se ek row neeche jayenge, column j same rahega.
            // Check karo ki row boundary ke andar hai,
            // cell land ('1') hai aur abhi visited nahi hai.
            if (i + 1 <= m - 1 && grid[i + 1][j] == '1'
                    && visited[i + 1][j] == false) {

                // Neeche wale connected land cell par DFS lagao
                dfs(i + 1, j, grid, visited);
            }

            // 3. LEFT direction check karo
            // j-1 se ek column left jayenge, row i same rahegi.
            // Check karo ki column boundary ke andar hai,
            // cell land ('1') hai aur abhi visited nahi hai.
            if (j - 1 >= 0 && grid[i][j - 1] == '1'
                    && visited[i][j - 1] == false) {

                // Left wale connected land cell par DFS lagao
                dfs(i, j - 1, grid, visited);
            }

            // 4. RIGHT direction check karo
            // j+1 se ek column right jayenge, row i same rahegi.
            // Check karo ki column boundary ke andar hai,
            // cell land ('1') hai aur abhi visited nahi hai.
            if (j + 1 <= n - 1 && grid[i][j + 1] == '1'
                    && visited[i][j + 1] == false) {

                // Right wale connected land cell par DFS lagao
                dfs(i, j + 1, grid, visited);
            }

            // Jab kisi bhi direction mein unvisited connected land nahi milega,
            // toh DFS return ho jayega (implicit base case).
        }

        public int numIslands(char[][] grid) {

            int m = grid.length, n = grid[0].length;

            // Har cell ka visited status maintain karne ke liye 2D array
            boolean[][] visited = new boolean[m][n];

            // Total islands count karne ke liye
            int count = 0;

            // Grid ki har row traverse karo
            for (int i = 0; i < m; i++) {

                // Current row ke har column ko traverse karo
                for (int j = 0; j < n; j++) {

                    // Check karo:
                    // 1. Kya current cell land ('1') hai?
                    // 2. Kya current cell abhi tak visited nahi hai?
                    if (grid[i][j] == '1' && visited[i][j] == false) {

                        // Ek naye island se DFS start karo
                        // DFS is island ke saare connected land cells visit karega
                        dfs(i, j, grid, visited);

                        // Ek complete island traverse ho gaya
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
