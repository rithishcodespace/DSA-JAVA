// in-place rotation -> array reversing method

// tc: O(n)
// sc: O(1)

class Solution {
    public void rotate(int[] nums, int k) {
        k = k%nums.length;

        // reverse the entire array
        reverse(0, nums.length-1, nums);

        // reverse the first k
        reverse(0, k-1, nums);

        // reverse the remaining section
        reverse(k, nums.length-1, nums);
    }
    public void reverse(int i, int j, int[] nums){
        while(i<j){
            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;

            i++;j--;
        }
    }
}

// question: nums = [1,2,3,4,5,6,7], k = 3
// dry run:
// reverse the entire array -> 7 6 5 4 3 2 1
// reverse the first 3 index -> 5 6 7 4 3 2 1
// reverse the remaining section -> 5 6 7 1 2 3 4