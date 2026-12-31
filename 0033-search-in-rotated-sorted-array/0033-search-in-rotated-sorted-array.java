// find which half is sorted

class Solution {
    public int search(int[] nums, int target) {
        int l=0, r=nums.length-1;

        while(l<r){
            int mid = l+(r-l)/2;

            if(nums[mid] == target)return mid;
            if(nums[l] <= nums[mid]){ // left half sorted
                if(nums[l] <= target && target <= nums[mid]){ // target exists inside left half
                    
                }
                else{

                }
            }
            else{ // right half sorted
                if(nums[l] <= target && target <= nums[mid]){ // target exists inside right half

                }
                else{

                }
            }
        }
    }
}