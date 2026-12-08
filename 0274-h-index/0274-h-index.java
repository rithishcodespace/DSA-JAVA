class Solution {
    public int hIndex(int[] citations) {
        int h = 0;
        
        // sort in desc
        Arrays.sort(citations);
        int l=0, r=citations.length-1;
        while(l < r){
            int temp = citations[l];
            citations[l] = citations[r];
            citations[r] = temp;
            l++;r--;
        }

        // find max h
        for(int i=0;i<citations.length;i++){
            int len = i+1;

            if(citations[i] >= len)h=len;
            else break;
        }
        
        return h;
    }
}