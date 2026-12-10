class Solution {
    public int maxArea(int[] height) {
        int l=0, r=height.length-1, max=0;

        while(l<r){
            int h = Math.min(height[l], height[r]);
            int w = r-l;

            int area = h*w;
            max = Math.max(max, area);

            if(height[l] < height[r])l++;
            else r--;
        }

        return max;
    }
}