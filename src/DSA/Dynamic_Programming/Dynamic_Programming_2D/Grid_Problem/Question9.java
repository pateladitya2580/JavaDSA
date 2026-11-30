package DSA.Dynamic_Programming.Dynamic_Programming_2D.Grid_Problem;

//2DP problem
//LeetCode 62. Unique Paths Problem by (Recursion + Memoization)
public class Question9 {
    class Solution {
        public int uniquePaths(int m, int n) {
            // row : 0 to m-1 | col : 0 to n-1
            int[][] dp = new int[m][n];
            for(int i = 0 ;i<m;i++){
                for(int j = 0;j<n;j++){
                    dp[i][j] = -1;
                }
            }
            return paths(0,0,m,n,dp);
        }
        public int paths(int row,int col,Integer m ,Integer n,int[][]dp){
            if(row>=m || col >= n) return 0;
            if(row == m-1 && col == n-1) return 1;
            if(dp[row][col]!= -1) return dp[row][col];
            int rightways = paths(row,col+1,m,n,dp);
            int downways = paths(row+1,col,m,n,dp);
            return dp[row][col] = rightways + downways;
        }
    }
    static void main(String[] args) {

    }
}
