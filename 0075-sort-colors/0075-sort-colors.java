// 0000 1111 [unsorted part] 2222

// Dutch Natioinal Flag Algorithm

// 0 to low-1 -> 0's
// low to mid-1 -> 1's
// mid to high -> unsorted(actual question)
// high + 1 to n-1 -> 2's

// if mid is,
          // 0 => swap(mid,low) -> low++,mid++
          // 1 => mid++
          // 2 => swap(mid,high+1) -> high--

// in this process the unsorted part shrinks and disappers

class Solution {
    public void sortColors(int[] nums) {
        int low=0, medium=0, high=nums.length-1;

        while(medium <= high){
            if(nums[medium] == 0){
                swap(nums, low, medium);
                low++;medium++;
            }
            else if(nums[medium] == 1){
                medium++;
            }
            else{
                swap(nums, high, medium);
                high--;
            }
        }
    }
    public void swap(int[] nums, int idx1, int idx2){
        int temp = nums[idx1];
        nums[idx1] = nums[idx2];
        nums[idx2] = temp;
    }
}