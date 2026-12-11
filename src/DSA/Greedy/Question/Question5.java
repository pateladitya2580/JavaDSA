package DSA.Greedy.Question;

import java.util.HashMap;
import java.util.HashMap;
//LeetCode 781. Rabbits in Forest
public class Question5 {
    class Solution {
        public int numRabbits(int[] answers) {

            HashMap<Integer, Integer> map = new HashMap<>();

            // Step 1: Har answer ki frequency count karenge
            for (int key : answers) {

                if (map.containsKey(key)) {
                    // Agar answer pehle se map mein hai,
                    // toh uski frequency 1 se increase kar do
                    map.put(key, map.get(key) + 1);
                }
                else {
                    // Agar answer pehli baar mila hai,
                    // toh uski frequency 1 se initialize karo
                    map.put(key, 1);
                }
            }

            // Step 2: Minimum total rabbits calculate karenge
            int total = 0;

            // Map ke har unique answer par iterate karenge
            for (int key : map.keySet()) {

                // Same answer dene wale total rabbits ki sankhya
                int count = map.get(key);

                // Agar rabbit ka answer key hai,
                // toh uske same colour group mein key + 1 rabbits honge
                int groupSize = key + 1;

                // Minimum required groups calculate karenge
                // Ceiling Division: agar last group partially filled hai,
                // tab bhi us group ki poori capacity count hogi
                int groups = (count + groupSize - 1) / groupSize;

                // Greedy: Minimum rabbits ke liye har group ki
                // maximum capacity consider karenge
                total += groups * groupSize;
            }

            // Sabhi answers ke groups ka total return karenge
            return total;
        }
    }
    //Minimum rabbits पाने ke liye maximum group capacity use karna — yahi greedy choice hai.
    static void main(String[] args) {

    }
}
