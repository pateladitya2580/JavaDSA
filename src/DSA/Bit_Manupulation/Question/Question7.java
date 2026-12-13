package DSA.Bit_Manupulation.Question;

import java.util.HashMap;

//LeetCode 260 .Single Number 3
public class Question7 {
    //Method 1
//    class Solution {
//        public int[] singleNumber(int[] nums) {
//            int []ans = new int[2];
//            HashMap<Integer,Integer> map = new HashMap<>();
//            for(int key : nums){
//                if(map.containsKey(key)){
//                    int freq = map.get(key);
//                    map.put(key,freq+1);
//                }
//                else{
//                    map.put(key,1);
//                }
//            }
//            int i = 0;
//            for(int ele: map.keySet()){
//                if( map.get(ele) == 1){
//                    ans[i++] = ele;
//                }
//            }
//            return ans;
//        }
//    }
    //Method 2 by bit Manipulation

    class Solution {
        public int[] singleNumber(int[] nums) {

            // Step 1: Sabhi elements ka XOR karenge.
            // Duplicate elements cancel ho jayenge kyunki a ^ a = 0.
            // Finally, xor mein dono unique numbers ka XOR bachega.
            int xor = 0;

            for (int ele : nums) {
                xor ^= ele;
            }

            // Step 2: XOR ki rightmost set bit ko remove karenge.
            // x & (x - 1) operation rightmost set bit ko 0 kar deta hai.
            int rightBitoff = xor & (xor - 1);

            // Step 3: Rightmost set bit ko isolate karke mask banayenge.
            // XOR karne se common bits cancel ho jayengi aur removed bit
            // mask mein akeli 1 bankar bach jayegi.
            // Ye wahi bit hai jahan dono unique numbers different hain.
            int mask = xor ^ rightBitoff;

            // Step 4: Ab mask ki help se elements ko 2 groups mein divide karenge.
            // Selected bit 0 hone par element Group 1 mein jayega.
            // Selected bit 1 hone par element Group 2 mein jayega.
            // Dono unique numbers alag groups mein hi jayenge,
            // kyunki mask ki selected bit dono mein different hai.
            int b1 = 0, b2 = 0;

            for (int ele : nums) {

                // Element ki selected bit check karenge.
                if ((ele & mask) == 0) {

                    // Selected bit 0 hai, toh Group 1 mein XOR karenge.
                    // Duplicate elements yahan bhi cancel ho jayenge.
                    b1 ^= ele;

                } else {

                    // Selected bit 1 hai, toh Group 2 mein XOR karenge.
                    // Duplicate elements yahan bhi cancel ho jayenge.
                    b2 ^= ele;
                }
            }

            // Step 5: Dono groups mein ek-ek unique number bachega.
            // Isliye dono unique numbers ko answer array mein store karenge.
            int[] ans = {b1, b2};

            return ans;
        }
    }

    static void main(String[] args) {

    }
}
/*
1. Sabse pehle XOR kiya, jisse duplicate elements cancel ho gaye aur dono
   unique numbers ka XOR mila.
2. Us XOR ki rightmost set bit isolate karke mask banaya.
3. Mask mein sirf wahi particular bit 1 hai, jahan dono unique numbers
   different hain.
4. Ab har element ka mask ke saath AND kiya.
5. Us particular bit ke according elements ko 2 groups mein divide kiya:
   - Bit 0 → Group 1
   - Bit 1 → Group 2
6. Dono unique numbers alag groups mein honge, kyunki unki selected bit
   different hai.
7. Har group mein XOR karne se duplicate elements cancel ho jayenge aur
   ek-ek unique number mil jayega.

   Tumhari last line sabse important hai:

  Dono unique elements alag groups mein isliye ja rahe hain kyunki mask
  banane ka base hi dono unique elements ka XOR hai.
 */