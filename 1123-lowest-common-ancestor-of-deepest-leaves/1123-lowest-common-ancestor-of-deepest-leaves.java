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
    class Pair{
        int height;
        TreeNode lca;

        Pair(int height, TreeNode lca){
            this.height = height;
            this.lca = lca;
        }
    }
    public TreeNode lcaDeepestLeaves(TreeNode root) {
        return dfs(root).lca;
    }
    public Pair dfs(TreeNode root){
        if(root == null){
            return new Pair(-1,null);
        }
        Pair L = dfs(root.left);
        Pair R = dfs(root.right);

        int height = 1 + Math.max(L.height , R.height);

        TreeNode ans;
        if(L.height == R.height){
            ans =  root;
        }
        else if(L.height > R.height){
            ans =  L.lca;
        }
        else{
            ans = R.lca;
        }

        return new Pair(height,ans);
    }
}