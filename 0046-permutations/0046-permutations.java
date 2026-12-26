// idx -> pos on answer array

class Solution {
    public List<List<Integer>> permute(int[] nums) {
        int[] vis = new int[nums.length];
        List<List<Integer>> ans = new ArrayList<>();

        recursion(0, vis, nums, ans, new ArrayList<>());
        return ans;
    }
    public void recursion(int idx, int[] vis, int[] nums, List<List<Integer>> ans, List<Integer> perm){
        if(idx >= nums.length){ 
            ans.add(new ArrayList<>(perm));
            return;
        }

        for(int i=0;i<nums.length;i++){
            if(vis[i] == 0){
                perm.add(nums[i]);
                vis[i] = 1;

                recursion(idx+1, vis, nums, ans, perm);

                // backtrack
                perm.remove((Integer)nums[i]);
                vis[i] = 0;
            }
        }
    }
}