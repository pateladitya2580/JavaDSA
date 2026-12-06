package DSA.BackTraking.Question;

import java.util.ArrayList;
import java.util.List;

//LeetCode 46 Permutation
public class Question_2_b {

    class Solution {

        public void helper(int[] nums, List<Integer> ds, boolean[] isValid, List<List<Integer>> ans) {

            int n = nums.length;

            // Base Case: Jab current permutation ka size nums ke size ke equal ho jaye
            if (ds.size() == n) {

                List<Integer> list = new ArrayList<>();

                // Current permutation ko copy karke list mein store kar rahe hain
                for (int i = 0; i < ds.size(); i++) {
                    list.add(ds.get(i));
                }

                // Complete permutation ko final answer mein add kar do
                ans.add(list);
                return;
            }

            // Har index par jaakar check karenge ki element use hua hai ya nahi
            for (int i = 0; i < nums.length; i++) {

                // Agar current index pehle use nahi hua hai
                if (isValid[i] == false) {

                    // Current element ko permutation mein add karo
                    ds.add(nums[i]);

                    // Mark kar do ki ye index use ho chuka hai
                    isValid[i] = true;

                    // Next element choose karne ke liye recursive call
                    helper(nums, ds, isValid, ans);

                    // Backtracking: Recursive call complete hone ke baad
                    // Current index ko dobara available kar do
                    isValid[i] = false;

                    // Current element ko ds se remove kar do
                    ds.remove(ds.size() - 1);
                }
            }
        }

        public List<List<Integer>> permute(int[] nums) {

            // Saari possible permutations store karne ke liye
            List<List<Integer>> ans = new ArrayList<>();

            // Current permutation banane ke liye
            List<Integer> ds = new ArrayList<>();

            // Initially sabhi indexes unused hain (default value false)
            boolean[] isValid = new boolean[nums.length];

            // Permutation generate karne ke liye helper call
            helper(nums, ds, isValid, ans);

            return ans;
        }
    }

    static void main(String[] args) {

    }
}
