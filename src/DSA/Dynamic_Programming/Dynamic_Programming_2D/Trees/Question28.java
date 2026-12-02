package DSA.Dynamic_Programming.Dynamic_Programming_2D.Trees;
//LeetCode 300. Longest Increasing Subsequence
public class Question28 {
    class Solution {
        public int lengthOfLIS(int[] nums) {
            int n = nums.length;

            // dp[i] = nums[i] par end hone wali Longest Increasing Subsequence ki length
            int[] dp = new int[n];

            int max = 0;

            // Har element ko ek baar LIS ka ending element maan rahe hain
            for (int i = 0; i < n; i++) {

                // Current element se pehle ke sabhi elements check karenge
                for (int j = 0; j <= i - 1; j++) {

                    // Agar previous element current element se chhota hai
                    // Toh nums[i] ko uski increasing subsequence mein add kar sakte hain
                    if (nums[j] < nums[i]) {

                        // Previous subsequence ki maximum length store karenge
                        dp[i] = Math.max(dp[i], dp[j]);
                    }
                }

                // Current element khud bhi ek valid subsequence hai
                // Isliye length mein 1 add karenge
                dp[i] += 1;

                // Ab tak ki maximum LIS length update karenge
                max = Math.max(max, dp[i]);
            }

            // Puri array mein maximum LIS length return karenge
            return max;
        }
    }
    static void main(String[] args) {

    }
}
