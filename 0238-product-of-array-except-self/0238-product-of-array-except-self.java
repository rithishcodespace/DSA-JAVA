class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] result = new int[nums.length];

        int num = 1;
        int[] prefix_pro = new int[nums.length];
        for(int i=0;i<nums.length;i++){
            num = num*nums[i];
            prefix_pro[i] = num;
        }

        num = 1;
        int[] suffix_pro = new int[nums.length];
        for(int i=nums.length-1;i>=0;i--){
            num = num*nums[i];
            suffix_pro[i] = num;
        }

        for(int i=0;i<nums.length;i++){
            int leftProd = (i-1 >= 0) ? prefix_pro[i-1] : 1;
            int rightProd = (i+1 < nums.length) ? suffix_pro[i+1] : 1;

            result[i] = leftProd*rightProd;
        }

        return result;
    }
}