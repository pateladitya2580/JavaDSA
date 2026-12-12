package DSA.Bit_Manupulation.Question;
//LeetCode 136 . Single Number
public class Question2 {
    class Solution {
        public int singleNumber(int[] nums) {
            int ans = 0;
            for(int ele:nums){
                ans = ans ^ ele;
            }
            return ans;
        }
    }
    static void main(String[] args) {

    }
}
