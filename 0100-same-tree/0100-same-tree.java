class Solution {
    public boolean isSameTree(TreeNode p, TreeNode q) {
        return in_order(p, q);        
    }
    public boolean in_order(TreeNode root1, TreeNode root2){
        if(root1 != null && root2 == null)return false;
        else if(root1 == null && root2 != null)return false;

        if(root1 == null && root2 == null)return true;

        boolean left = in_order(root1.left, root2.left);
        boolean right = in_order(root1.right, root2.right);

        return left && right && root1.val == root2.val;
    }
}