package DSA.Dynamic_Programming.Dynamic_Programming_2D.Trees;
//LeetCode 96. Unique Binary Search Trees
public class Question27 {
    class Solution {
        public int numTrees(int n) {
            if(n <=1) return 1;
            int []dp = new int[n+1];
            dp[0] = 1;
            dp[1] = 1;
            dp[2] = 2;
            for(int i=3;i<=n;i++) {
                for (int j = 1; j <=i ; j++) {
                    dp[i] += dp[j-1] * dp[i-j];
                }
            }
            return dp[n];
        }
    }
    static void main(String[] args) {

    }
}
