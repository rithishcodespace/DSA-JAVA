// find which half is sorted

class Solution {
    public int search(int[] nums, int target) {
        int l=0, r=nums.length-1;

        while(l<=r){
            int mid = l+(r-l)/2;

            if(nums[mid] == target)return mid;
            if(nums[l] <= nums[mid]){ // left half sorted
                if(nums[l] <= target && target <= nums[mid]){ // target exists inside left half
                    r=mid-1;
                }
                else{
                    l=mid+1;
                }
            }
            else{ // right half sorted
                if(nums[mid] <= target && target <= nums[r]){ // target exists inside right half
                    l=mid+1;
                }
                else{
                    r=mid-1;
                }
            }
        }

        return -1;
    }
}