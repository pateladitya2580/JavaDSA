package DSA.Dynamic_Programming.Dynamic_Programming_2D.LCS;
//LeetCode 1143 Longest Common Subsequence
public class Question20 {
    class Solution {
        public int lcs(int i ,int j ,StringBuilder a,StringBuilder b,int[][] dp){
            if(i<0 || j<0) return 0;
            if(dp[i][j] != -1) return dp[i][j];
            if(a.charAt(i) == b.charAt(j)){
                return dp[i][j] = 1 + lcs(i-1,j-1,a,b,dp);
            }
            else{
                return dp[i][j] = Math.max(lcs(i-1,j,a,b,dp),lcs(i,j-1,a,b,dp));
            }
        }
        public int longestCommonSubsequence(String text1, String text2) {
            StringBuilder a = new StringBuilder(text1);
            StringBuilder b = new StringBuilder(text2);
            int m = a.length();
            int n = b.length();
            //i = m-1 to 0 | j = n-1 to 0
            int[][] dp = new int [m][n];
            for(int i = 0; i < dp.length; i++){
                for(int j = 0; j <dp[0].length; j++){
                    dp[i][j] = -1;
                }
            }
            return lcs(m-1,n-1,a,b,dp);
        }
        // by tablation
//        public int longestCommonSubsequence(String text1, String text2) {
//            StringBuilder a = new StringBuilder(text1);
//            StringBuilder b = new StringBuilder(text2);
//            int m = a.length();
//            int n = b.length();
//            //i = m-1 to 0 | j = n-1 to 0
//            int[][] dp = new int [m][n];
//            for(int i = 0; i < dp.length; i++){
//                for(int j = 0; j <dp[0].length; j++){
//                    int p = (i>= 1 && j >= 1) ? dp[i-1][j-1] : 0;
//                    int q = (j>= 1) ? dp[i][j-1] : 0;
//                    int r = (i >= 1 ) ? dp[i-1][j] : 0;
//                    if(a.charAt(i) == b.charAt(j)){
//                        dp[i][j] = 1 + p;
//                    }
//                    else{
//                        dp[i][j] = Math.max(q,r);
//                    }
//                }
//            }
//            return dp[m-1][n-1];
//        }
    }
    static void main(String[] args) {

    }
}
