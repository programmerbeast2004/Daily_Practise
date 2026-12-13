// Last updated: 12/13/2026, 9:33:07 AM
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
    int maxDiff=0;
    public boolean isBalanced(TreeNode root) {
        helper(root,0);
        return maxDiff<=1;
    }
    public  int helper(TreeNode node,int depth){
        if(node==null) return depth;
        int l=helper(node.left,depth+1);
        int r=helper(node.right,depth+1);

        maxDiff=Math.max(maxDiff,Math.abs(l-r));
        return Math.max(l,r);
    }
}