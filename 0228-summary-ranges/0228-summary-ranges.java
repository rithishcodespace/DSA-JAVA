class Solution {
    public List<String> summaryRanges(int[] nums) {
        List<String> result = new ArrayList<>();
        if(nums.length == 0)return result;
        
        int prev = nums[0], start = nums[0];

        for(int i=1;i<nums.length;i++){
            int curr = nums[i];
            if(curr-prev != 1){
                if(start == prev)result.add(String.valueOf(prev));
                else{
                    result.add(String.valueOf(start) + "->" + String.valueOf(prev));
                }

                start = curr;
            }
            prev = curr;
        }

        // left out ones
        if(start == prev)result.add(String.valueOf(prev));
        else{
            result.add(String.valueOf(start) + "->" + String.valueOf(prev));
        }

        return result;
    }
}