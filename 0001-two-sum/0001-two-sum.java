// time: O(n)
// space: O(n)

class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> hmap = new HashMap<>();

        for(int i=0;i<nums.length;i++){
            int req = target-nums[i];

            if(hmap.containsKey(req))return new int[]{hmap.get(req),i};

            hmap.put(nums[i], i);
        }

        return new int[]{-1,-1};
    }
}