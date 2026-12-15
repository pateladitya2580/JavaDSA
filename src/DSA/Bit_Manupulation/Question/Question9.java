package DSA.Bit_Manupulation.Question;
//LeetCode 190 Reverse Bits
public class Question9 {
    class Solution {
        public int reverseBits(int n) {
            int i = 0 ,j = 31;
            while(i<j){
                int iMask = (1<<i), jMask = (1<<j);
                boolean iOn = ((n&iMask) != 0);
                boolean jOn = ((n&jMask) != 0);
                if(iOn != jOn){
                    n ^= iMask;//ith bit is now flipped
                    n ^= jMask;//jth bit is now flipped
                }
                i++;
                j--;
            }
            return n;
        }
    }
    static void main(String[] args) {

    }
}
