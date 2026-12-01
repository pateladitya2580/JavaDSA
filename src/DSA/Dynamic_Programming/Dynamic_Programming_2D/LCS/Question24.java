package DSA.Dynamic_Programming.Dynamic_Programming_2D.LCS;
//LeetCode 647 Palindromic Substrings by Tabulation
public class Question24 {
    class Solution {
        public int countSubstrings(String s) {
            int n = s.length();
            int count = 0;

            // dp[i][j] = 1 ka matlab substring s(i...j) palindrome hai
            int[][] dp = new int[n][n];

            // k substring ki length ko indirectly represent kar raha hai
            // k = 0 se start karne par pehle length 1, fir 2, fir 3... ke substrings check honge
            for(int k = 0; k < n; k++){

                // i = substring ka starting index
                // j = substring ka ending index
                int i = 0, j = k;

                // Jab tak j string ki length ke andar hai,
                // tab tak current substring check karte rahenge
                while(j < n){

                    // Case 1: Single character substring
                    // Har single character apne aap me palindrome hota hai
                    if(i == j) {
                        dp[i][j] = 1;
                        count++;
                    }

                    // Case 2: 2 length ka substring
                    // Dono characters same hain toh palindrome hoga
                    else if(j == i+1){
                        if(s.charAt(i) == s.charAt(j)){
                            dp[i][j] = 1;
                            count++;
                        }
                    }

                    // Case 3: Substring ki length 2 se greater hai
                    // Pehle outer characters equal hone chahiye
                    // Aur andar wala substring bhi palindrome hona chahiye
                    else{
                        if(s.charAt(i) == s.charAt(j)){

                            // Agar inner substring palindrome hai,
                            // toh outer characters add karne par bhi palindrome hoga
                            if(dp[i+1][j-1] == 1){
                                dp[i][j] = 1;
                                count++;
                            }
                        }
                    }

                    // Starting aur ending index dono ko
                    // ek step aage shift karte hain
                    i++;
                    j++;
                }
            }

            // Total palindromic substrings return kar rahe hain
            return count;
        }
    }
    static void main(String[] args) {

    }
}
