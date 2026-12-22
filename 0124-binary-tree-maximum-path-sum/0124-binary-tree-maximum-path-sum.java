// A path is a single line and it won't have two branches
// consider each node as a part of a path, curr + left + right
// since a path won't include both branch, pass only one subtree result

class Solution {
    int max = Integer.MIN_VALUE;
    public int maxPathSum(TreeNode root) {
        preorder(root);
        return max;
    }
    public int preorder(TreeNode root){
        if(root == null)return 0;

        // if a branch reduces the sum, omit it
        int left = Math.max(0,preorder(root.left)); 
        int right = Math.max(0,preorder(root.right));

        max = Math.max(max, root.val + left + right);

        return root.val + Math.max(left, right);
    }
}