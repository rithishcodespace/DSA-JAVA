class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        recursion(0, candidates, target, ans, new ArrayList<>());
        return ans;
    }
    public void recursion(int idx, int[] candidates, int target, List<List<Integer>> ans, List<Integer> list){
        if(idx >= candidates.length || target <= 0){
            if(target == 0){
                ans.add(new ArrayList<>(list));
            }
            return;
        }

        // pick
        list.add(candidates[idx]);
        recursion(idx, candidates, target-candidates[idx], ans, list);
        list.remove(list.size()-1); // backtrack
        // not-pick
        recursion(idx+1, candidates, target, ans, list);
    }
}