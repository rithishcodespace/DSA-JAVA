// solve it recursively
// in each sub problem -> find the middle element

class Solution {
    public TreeNode sortedArrayToBST(int[] nums) {
        return tree(nums, 0, nums.length-1);
    }
    public TreeNode tree(int[] nums, int l, int r){
        if(l>r)return null;

        int mid = (l+r)/2;
        TreeNode root = new TreeNode(nums[mid]);

        // left side
        TreeNode left = tree(nums, l, mid-1);

        // right side
        TreeNode right = tree(nums, mid+1, r);

        // attach left and right to tree
        root.left = left;
        root.right = right;

        return root;
    }
}