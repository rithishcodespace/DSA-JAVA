// inorder gives sorted order

class Solution {
    int ans = -1,k;
    public int kthSmallest(TreeNode root, int k) {
        this.k=k;
        inorder(root);
        return ans;
    }
    public void inorder(TreeNode root){
        if(root == null)return;

        inorder(root.left);

        k--;
        if(k == 0 && ans == -1){
            ans = root.val;
            return;
        }

        inorder(root.right);
    }
}