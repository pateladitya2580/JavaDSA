package DSA.Bit_Manupulation.Question;
//LeetCode 191 No. of 1 Bits
public class Question4 {
    class Solution {
        public int hammingWeight(int n) {
            int count = 0;
            while(n != 0){
                n = n&(n-1);
                count++;
            }
            return count;
        }
    }
    static void main(String[] args) {

    }
}
