// find which part contains the minimum

class Solution {
    public int findMin(int[] nums) {
        int l=0, r=nums.length-1;

        while(l<r){ // l and r should be not be at same index
            int mid = l+(r-l)/2;

            if(nums[mid] > nums[r]){ // right half contains min
                l=mid+1;
            }
            else{ // left half contains min (dont avoid mid)
                r=mid;
            }
        }

        return nums[l];
    }
}