class Solution {
    public boolean hasPathSum(TreeNode root, int targetSum) {
        return in_order(root, targetSum);
    }
    public boolean in_order(TreeNode root, int targetSum){
        if(root == null)return false;

        // leaf node
        if(root.left == null && root.right == null){
            return targetSum-root.val == 0;
        }

        boolean left = in_order(root.left, targetSum-root.val);
        boolean right = in_order(root.right, targetSum-root.val);

        return left || right;
    }
}