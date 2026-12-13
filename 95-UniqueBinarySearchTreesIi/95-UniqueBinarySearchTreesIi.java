// Last updated: 12/13/2026, 9:33:29 AM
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
    public List<TreeNode> generateTrees(int n) {
        return dfs(1,n);
    }
    public List<TreeNode>dfs(int i,int j){
        List<TreeNode>res=new ArrayList<>();
        if(i>j){
        res.add(null);
        return res;
        }
        for(int x=i;x<=j;x++){
            List<TreeNode> lts=dfs(i,x-1);
            List<TreeNode> rts=dfs(x+1,j);
            for(TreeNode lt:lts){
                for(TreeNode rt:rts){
                    TreeNode root=new TreeNode(x,lt,rt);
                    res.add(root);
                }
            }
        }
        return res;
    }
}