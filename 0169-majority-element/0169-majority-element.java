// // Moore's Voting Algorithm, to get O(1) space complexity
// When two different elements meet, they cancel each other's votes.
// When two same elements meet, they strengthen that candidate's position.

class Solution {
    public int majorityElement(int[] nums) {
        int candidate = nums[0], count = 1;

        for(int i=1;i<nums.length;i++){
            if(nums[i] == candidate)count++;
            else{
                if(count == 0){
                    candidate = nums[i];
                    count = 1;
                }
                else count--;
            }
        }

        return candidate;
    }
}