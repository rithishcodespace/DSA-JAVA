// pre-order traversal
// at each level, set the visited node to that level (index)

class Solution {
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> list = new ArrayList<>();
        pre_order(root, list, 0);
        return list;
    }
    public void pre_order(TreeNode root, List<Integer> list, int level){
        if(root == null)return;

        if(list.size() <= level)list.add(root.val);
        else list.set(level, root.val);
        
        pre_order(root.left, list, level+1);
        pre_order(root.right, list, level+1);

    }
}