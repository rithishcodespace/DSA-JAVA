// Backtracking (Pick / Not Pick)
// Not DP because there are no overlapping subproblems.

// Time: O(n log n + n × 2^n) = O(n × 2^n)
// Space: O(n)              // Auxiliary (includes sorting stack + recursion + current subset)
// Output Space: O(n × 2^n)

// duplicate removal logic
    // When you decide NOT to pick an element, you skip all its duplicates as well.
    // Because picking a later duplicate instead of the current duplicate would generate the same subset.

class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(nums);
        recursion(0, nums, ans, new ArrayList<>());
        return ans;
    }
    public void recursion(int idx, int[] nums, List<List<Integer>> ans, List<Integer> list){
        if(idx == nums.length){
            ans.add(new ArrayList<>(list));
            return;
        }

        // pick
        list.add(nums[idx]);
        recursion(idx+1, nums, ans, list);

        // backtrack
        list.remove(list.size()-1);

        // not pick
        // remove duplicates
        while(idx+1 < nums.length && nums[idx] == nums[idx+1]){
            idx++;
        }

        recursion(idx+1, nums, ans, list);
    }
}