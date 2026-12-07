class Solution {
    public int removeDuplicates(int[] nums) {
        int idx=0, count=0;

        for(int i=0;i<nums.length;i++){
            if(i == 0 || nums[idx-1] != nums[i]){
                nums[idx++] = nums[i];
                count++;
            }
        }

        return count;
    }
}