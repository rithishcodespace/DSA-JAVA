// no.of nodes in a complete binary tree (fully filled) = n^len - 1
// from root check whether left and right height are same, if yes apply this formula
// else go to left and right nodes and check this until they satisfy, and add it to parent
// left height + 1 + right height

class Solution {
    public int countNodes(TreeNode root) {
        return dfs(root);
    }
    public int dfs(TreeNode root){
        int lh = leftHeight(root);
        int rh = rightHeight(root);

        if(lh == rh)return (int)Math.pow(2,lh)-1; // fully complete
        else{
            return dfs(root.left) + 1 + dfs(root.right);
        }
    }
    public int leftHeight(TreeNode root){
        int len=0;

        while(root != null){
            root = root.left;
            len++;
        }

        return len;
    }
    public int rightHeight(TreeNode root){
        int len=0;

        while(root != null){
            root = root.right;
            len++;
        }

        return len;
    }
}