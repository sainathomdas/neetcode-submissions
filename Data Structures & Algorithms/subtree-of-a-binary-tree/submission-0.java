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

    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        return solve(root, subRoot);
    }

    boolean solve(TreeNode root, TreeNode subRoot) {
        if (root == null) {
            return root == subRoot;
        }

        if(root.val == subRoot.val) {
            if(check(root, subRoot)) return true;
        }

        boolean left = solve(root.left, subRoot);
        boolean right = solve(root.right, subRoot);
        return left || right;
    }

    boolean check(TreeNode root1, TreeNode root2) {
        if(root1 == null) return root1 == root2;
        if(root2 == null) return root2 == root1;
        if(root1.val == root2.val) {
            return check(root1.left, root2.left) &&
            check(root1.right, root2.right);
        }
        return false;
    }

    
}
