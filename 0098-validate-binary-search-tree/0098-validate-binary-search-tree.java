// inorder in bst gives sorted order

class Solution {
    public boolean isValidBST(TreeNode root) {
        List<Integer> list = new ArrayList<>();
        inorder(root, list);

        // check whether the array is sorted
        for(int i=1;i<list.size();i++){
            if(list.get(i-1) >= list.get(i)){
                return false;
            }
        }

        return true;
    }
    public void inorder(TreeNode root, List<Integer> list){
        if(root == null)return;

        inorder(root.left, list);
        list.add(root.val);
        inorder(root.right, list);
    }
}