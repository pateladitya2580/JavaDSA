package DSA.Bit_Manupulation.Question;
//LeetCode 220 minimum bit flips to convert number
public class Question5 {
    class Solution {
        public int minBitFlips(int start, int goal) {
            int n = start^goal;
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
