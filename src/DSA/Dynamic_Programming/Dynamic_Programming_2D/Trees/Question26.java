package DSA.Dynamic_Programming.Dynamic_Programming_2D.Trees;
// LeetCode 124. Binary Tree Maximum Path Sum
public class Question26 {
    class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
    }
    class Solution {
        static int maxSum;
        public int lineSum(TreeNode root) {
            if (root == null) return 0;
            int leftLineSum = lineSum(root.left);
            int rightLineSum = lineSum(root.right);
            int pathSum =  root.val;//extra
            if(leftLineSum > 0) pathSum += leftLineSum;//extra
            if(rightLineSum > 0) pathSum += rightLineSum;//extra
            maxSum = Math.max(maxSum, pathSum);//extra
            return root.val + Math.max(0,Math.max(leftLineSum, rightLineSum));
        }
        public int maxPathSum(TreeNode root) {
            maxSum = Integer.MIN_VALUE;
            lineSum(root);
            return maxSum;
        }
    }
    static void main(String[] args) {

    }
}
