// left side in_order
// right side in_order

class Solution {
    public boolean isSymmetric(TreeNode root) {
        return dfs(root.left, root.right);
    }
    public boolean dfs(TreeNode root1, TreeNode root2){
        if(root1 != null && root2 == null)return false;
        if(root1 == null && root2 != null)return false;

        if(root1 == null && root2 == null)return true;

        boolean left = dfs(root1.left, root2.right);
        boolean right = dfs(root1.right, root2.left);

        return root1.val == root2.val && left && right;
    }
}