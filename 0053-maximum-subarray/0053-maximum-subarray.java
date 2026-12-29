class Solution {
    public int maxSubArray(int[] nums) {
        int sum = 0, max = nums[0];

        for(int i=0;i<nums.length;i++){
            sum += nums[i];

            max = Math.max(max, sum); // update the max first 

            if(sum < 0){ // then reset, if needed (start a fresh subarray)
                sum = 0;
            }
        }

        return max;
    }
}