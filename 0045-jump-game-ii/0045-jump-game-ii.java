// Intuition:
// Explore the maximum reachable distance within the current jump range. Once you reach the end of that range, commit to another jump.

class Solution {
    public int jump(int[] nums) {
        int furthestEnd = 0, jumps = 0, currentEnd = 0;

        for(int i=0;i<nums.length-1;i++){
            int reach = i+nums[i];

            furthestEnd = Math.max(reach, furthestEnd);

            // max reachable index, after this i can't move
            if(i == currentEnd){
                currentEnd = furthestEnd;
                jumps++;
            }
        }

        return jumps;
    }
}