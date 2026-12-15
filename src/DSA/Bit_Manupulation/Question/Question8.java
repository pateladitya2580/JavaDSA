package DSA.Bit_Manupulation.Question;

import java.util.ArrayList;
import java.util.List;

//LeetCode 78 subsets
public class Question8 {
    class Solution {
        public List<List<Integer>> subsets(int[] nums) {
            List<List<Integer>> ans = new ArrayList<>();
            int n = nums.length;
            int total = (1 << n);
            for (int num = 0; num < total; num++) {
                List<Integer> list = new ArrayList<>();
                for (int bitIdx = 0; bitIdx < n; bitIdx++) {
                    int mask = (1 << bitIdx);
                    if ((num & mask) != 0) list.add(nums[bitIdx]);
                }
                ans.add(list);
            }
            return ans;
        }
    }
    static void main(String[] args) {

    }
}
