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
    int k;
    public int kthSmallest(TreeNode root, int k) {
        this.k = k;
        return inorder(root).val;
    }

    TreeNode inorder(TreeNode root) {
        if(root == null) return null;
        TreeNode found = inorder(root.left);
        if(found != null) return found;
        k--;
        if(k == 0) return root;
        return inorder(root.right);
       
    }
}
