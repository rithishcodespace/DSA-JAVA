class Solution {
    public TreeNode invertTree(TreeNode root) {
        post_order(root);   
        return root;     
    }
    public void post_order(TreeNode root){
        if(root == null)return;

        post_order(root.left);
        post_order(root.right);

        // swap the left and right nodes
        TreeNode temp = root.left;
        root.left = root.right;
        root.right = temp;
    }
}