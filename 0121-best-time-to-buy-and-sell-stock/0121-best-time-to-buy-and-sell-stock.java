class Solution {
    public int maxProfit(int[] prices) {
        int maxProf = 0, min = prices[0];

        for(int p : prices){
            if(p > min)maxProf = Math.max(maxProf, p-min);
            min = Math.min(min, p);
        }

        return maxProf;
    }
}