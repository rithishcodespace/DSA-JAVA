// case1 -> ans is int first subarray (normal kadane)
// case2 -> ans will be overlapped with second subarray (total sum - min subarray sum)

class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int max = nums[0], sum1 = 0, min = nums[0], sum2 = 0, total_sum = 0;

        for(int i=0;i<nums.length;i++){
            total_sum += nums[i];

            sum1 += nums[i];
            max = Math.max(sum1, max);
            
            if(sum1 < 0){
                sum1 = 0;
            }

            sum2 += nums[i];
            min = Math.min(sum2, min);

            if(sum2 > 0){
                sum2 = 0;
            }
        }

        // All elements are negative
        if (max < 0) return max;

        return Math.max(max,total_sum-min);
    }
}