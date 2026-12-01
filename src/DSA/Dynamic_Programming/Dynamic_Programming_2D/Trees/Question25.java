package DSA.Dynamic_Programming.Dynamic_Programming_2D.Trees;

import java.util.HashMap;

//LeetCode 543  Diameter of Binary Tree by ( Recursion + Memoization )
public class Question25 {
    class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
    }

    class Solution {

        // Kisi node ki height/levels calculate kar raha hai
        public int levels(TreeNode root, HashMap<TreeNode, Integer> dp) {
            if(root == null) return 0;

            // Agar is node ki height pehle calculate ho chuki hai
            // toh HashMap se directly return kar denge
            if(dp.containsKey(root)) {
                return dp.get(root);
            }

            // Left subtree ki height calculate karna
            int leftLevels = levels(root.left, dp);

            // Right subtree ki height calculate karna
            int rightLevels = levels(root.right, dp);

            // Current node ki height = 1 + left aur right me se maximum
            dp.put(root, 1 + Math.max(leftLevels, rightLevels));

            return dp.get(root);
        }

        // Har node ko diameter ka possible centre maan kar check kar rahe hain
        public int diameter(TreeNode root, HashMap<TreeNode, Integer> dp) {
            if(root == null) return 0;

            // Current node se pass hone wala diameter
            int dia = levels(root.left, dp) + levels(root.right, dp);

            // Left subtree ke andar maximum diameter
            int left = diameter(root.left, dp);

            // Right subtree ke andar maximum diameter
            int right = diameter(root.right, dp);

            // Teen possibilities me se maximum diameter return hoga
            return Math.max(dia, Math.max(left, right));
        }

        public int diameterOfBinaryTree(TreeNode root) {
            // DP HashMap main function me create ho raha hai
            HashMap<TreeNode, Integer> dp = new HashMap<>();

            // DP ko diameter function me pass kar rahe hain
            return diameter(root, dp);
        }
    }

    static void main(String[] args) {

    }
}
