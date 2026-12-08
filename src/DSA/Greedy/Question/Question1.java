package DSA.Greedy.Question;
import java.util.Arrays;
//LeetCode 1005. Maximize Sum Of Array After K Negations
public class Question1 {
    class Solution {
        public int largestSumAfterKNegations(int[] nums, int k) {

            // Sort the array in ascending order
            // Negative numbers will come first
            Arrays.sort(nums);

            int i = 0;

            // Traverse the array and convert negative numbers into positive
            // Continue only while negative numbers exist and k > 0
            while (i < nums.length && nums[i] < 0 && k > 0) {

                // Flip the sign of the current negative number
                nums[i] *= -1;

                i++;  // Move to the next element
                k--;  // One negation operation is used
            }

            // If remaining k is odd, one element must be negated once
            if (k % 2 == 1) {

                // Sort again to bring the smallest positive number at index 0
                Arrays.sort(nums);

                // Negate the smallest element to minimize the loss in sum
                nums[0] *= -1;
            }

            int sum = 0;

            // Calculate the sum of all array elements
            for (int s : nums) {
                sum += s;
            }

            // Return the maximum possible sum
            return sum;
        }
    }
    static void main(String[] args) {

    }
}
