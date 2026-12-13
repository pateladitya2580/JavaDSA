package DSA.Bit_Manupulation.Question;
//LeetCode 342 Power of Four
public class Question6 {
    class Solution {
        public boolean isperfectSquare(int n ){
            int root = (int)(Math.sqrt(n));
            return (root*root == n );
        }
        public boolean isPowerOfFour(int n) {
            if(n <= 0) return false;
            return ((n&(n-1)) == 0) && isperfectSquare(n);
            //return ((n&(n-1)) == 0) && (n%3 == 1);
        }
    }
    static void main(String[] args) {

    }
}
