// - Process the first occurrence of a number.
// - Skip its subsequent duplicates.

class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();

        Arrays.sort(nums); // to get two sum II and avoid duplicate sets

        for(int i=0;i<nums.length-2;i++){
            if(i>0 && nums[i] == nums[i-1])continue; // remove duplicates
            int x=i, y=i+1, z=nums.length-1;

            while(y < z){
                int sum = nums[x]+nums[y]+nums[z];

                if(sum == 0){
                    result.add(Arrays.asList(nums[x],nums[y],nums[z]));
                    y++;z--;

                    // remove duplicates
                    while(y<z && nums[y] == nums[y-1]){
                        y++;
                    }
                    while(y<z && nums[z] == nums[z+1]){
                        z--;
                    }
                }
                else if(sum > 0){
                    z--;
                }
                else y++;
            }
        }

        return result;
    }
}