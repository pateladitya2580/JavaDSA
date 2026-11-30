package DSA.Dynamic_Programming.Dynamic_Programming_2D.LCS;
//LeetCode 72. Edit Distance
public class Question23 {
    class Solution {
        public int minSteps(int i,int j ,StringBuilder a, StringBuilder b,int[][] dp){
            if(i== -1) return j+1;
            if(j== -1) return i+1;
            if(dp[i][j] != -1) return dp[i][j];
            if(a.charAt(i) == b.charAt(j)){
                return dp[i][j] = minSteps(i-1,j-1,a,b,dp);
            }
            else{
                int del= minSteps(i-1,j,a,b,dp);
                int ins= minSteps(i,j-1,a,b,dp);
                int rep= minSteps(i-1,j-1,a,b,dp);
                return dp[i][j] = 1 + Math.min(Math.min(del,ins),rep);
            }
        }
        public int minDistance(String word1, String word2) {
            StringBuilder a = new StringBuilder(word1);
            StringBuilder b = new StringBuilder(word2);
            int m = a.length(), n = b.length();
            int[][] dp = new int[m][n];// i -> m-1 to 0 | j = n-1 to 0
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    dp[i][j] = -1;
                }
            }
            return minSteps(m-1,n-1,a,b,dp);
        }
    }
    static void main(String[] args) {

    }
}
//movie
//love