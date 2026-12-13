package DSA.Bit_Manupulation.Question;
//LeetCode 231 Power of two
public class Question3 {
    class Solution {
        public boolean isPowerOfTwo(int n) {
            if(n<=0) return false;
            return ((n &(n-1)) == 0 );
        }
    }
    static void main(String[] args) {

    }
}
