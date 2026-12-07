// k -> length of the result array
// tc: O(n)
// sc: O(1)

class Solution {
    public int removeDuplicates(int[] nums) {
        if(nums.length <= 2)return nums.length;

        int idx=1, freq=1; // 1 and 1 initialization handles 1 and 2 freq of first number

        for(int i=1;i<nums.length;i++){
            if(nums[i] == nums[i-1]){
                freq++;
            }
            else{
                freq = 1;
            }

            if(freq <= 2){ 
                nums[idx++] = nums[i]; 
            }
        }

        return idx;
    }
}