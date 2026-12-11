package DSA.Greedy.Question;
//GFG – Maximum Product Subset of an Array
/*
Problem: Maximum Product Subset of an Array

Description:
You are given an integer array containing positive,
negative and zero elements.

Your task is to find a non-empty subset of the array
such that the product of all selected elements is maximum.

Rules:
1. You can select any number of elements.
2. Each element can be selected at most once.
3. The subset must contain at least one element.
4. You can skip any element.

Example 1:
Input:  {-4, -2, -3, 5, 0, 2}
Output: 120

Explanation:
Choose {-4, -3, 5, 2}
Product = (-4) * (-3) * 5 * 2 = 120

Example 2:
Input:  {-1, -2, -3}
Output: 2

Explanation:
Choose {-1, -2}
Product = (-1) * (-2) = 2

Expected Complexity:
Time Complexity: O(n)
Auxiliary Space: O(1)

Topic: Greedy + Arrays
*/
public class Question7 {

    class Solution {
        public long findMaxProduct(int[] arr) {

            long product = 1;
            int negCount = 0;
            int zeroCount = 0;
            int maxNegative = Integer.MIN_VALUE;

            for (int num : arr) {

                if (num == 0) {
                    zeroCount++;
                    continue;
                }

                if (num < 0) {
                    negCount++;
                    maxNegative = Math.max(maxNegative, num);
                }

                product *= num;
            }

            // All elements are zero
            if (zeroCount == arr.length) {
                return 0;
            }

            // Odd number of negative elements
            if (negCount % 2 != 0) {
                product /= maxNegative;
            }

            if (negCount == 1 && zeroCount == arr.length - 1) {
                return 0;
            };

            return product;
        }
    }
/*
Greedy strategy hai maximum positive product banane ke liye saare positive
numbers aur negative numbers ke maximum possible even-sized combination ko
select karna.
 */
    static void main(String[] args) {

    }
}
