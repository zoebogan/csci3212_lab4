/*  Uses recursion to iterate through the tree and checks
    for a valid path with the targetSum in both the right
    and left subtrees. 
    This approach uses a BFS.
*/
public class Solution112BFS {
    /**
     * Definition for a binary tree node.
     * public class TreeNode {
     *     int val;
     *     TreeNode left;
     *     TreeNode right;
     *     TreeNode() {}
     *     TreeNode(int val) { this.val = val; }
     *     TreeNode(int val, TreeNode left, TreeNode right) {
     *         this.val = val;
     *         this.left = left;
     *         this.right = right;
     *     }
     * }
    */
    class Solution {
        public boolean hasPathSum(TreeNode root, int targetSum) {
            if (root == null) {
                return false;
            }
            if (root.left == null && root.right == null) {
                return targetSum == root.val;
            }
            boolean leftSum = hasPathSum(root.left, targetSum - root.val);
            boolean rightSum = hasPathSum(root.right, targetSum - root.val);

            return leftSum || rightSum;
        }
    }
}