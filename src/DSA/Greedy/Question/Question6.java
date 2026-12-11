package DSA.Greedy.Question;

import java.util.ArrayList;
import java.util.Arrays;

//LeetCode 56. Merge Intervals
public class Question6 {

    class Solution {
        public int[][] merge(int[][] intervals) {

            // Step 1: Intervals ko unke starting point ke according
            // ascending order mein sort karenge.
            // a[0] aur b[0] dono intervals ke starting points hain.
            Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

            // Step 2: Merged intervals store karne ke liye ArrayList banayi.
            // Ismein har element ek 1D integer array (interval) hoga.
            // ArrayList dynamic hoti hai, isliye zaroorat ke according
            // intervals add kar sakte hain.
            ArrayList<int[]> list = new ArrayList<>();

            // Step 3: Sorted 2D array ke har row (1D interval) par iterate karenge.
            // current har iteration mein ek complete interval represent karega.
            for (int[] current : intervals) {

                // Step 4: Check karenge ki list empty hai ya current interval
                // ka starting point last merged interval ke ending point se bada hai.
                // Agar dono mein se koi condition true hai, toh overlap nahi hai
                // ya list mein abhi koi interval nahi hai.
                if (list.isEmpty() ||
                        current[0] > list.get(list.size() - 1)[1]) {

                    // Current interval ko bina change kiye list mein add kar do.
                    list.add(current);
                }
                else {

                    // Step 5: Overlap hai, isliye list ka last merged interval
                    // previous variable mein store karenge.
                    // list.size() - 1 last interval ka index deta hai.
                    int[] previous = list.get(list.size() - 1);

                    // Step 6: Dono intervals ka maximum ending point lenge.
                    // Previous interval ka ending point update hoga.
                    // previous aur list ka last element same array ko refer karte hain.
                    previous[1] = Math.max(previous[1], current[1]);
                }
            }

            // Step 7: ArrayList<int[]> ko int[][] (2D array) mein convert karenge.
            // list.size() se rows ki sankhya milegi.
            // Second [] empty hai kyunki har row ka size uske existing int[] se aayega.
            // Converted 2D array ko return kar denge.
            return list.toArray(new int[list.size()][]);
        }
    }
    static void main(String[] args) {

    }
}
