// dfs
// if found either p or q return it immediately, since even if another is in below, first found one would be the ancestor
// if both found on different branches, return the current node

class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if(root == null || root.val == p.val || root.val == q.val){
            return root;
        }

        TreeNode left = lowestCommonAncestor(root.left, p, q);
        TreeNode right = lowestCommonAncestor(root.right, p, q);

        if(left != null && right != null){
            return root; // return the immediate parent of p and q
        }

        if(left != null){
            return left; // found left, no matter if right exists below
        }

        return right; // found right, no matter if left exist's below
    }
}