class Solution {
    public int lengthOfLongestSubstring(String s) {
        int l=0, r=0, max=0;
        HashMap<Character,Integer> hmap = new HashMap<>();

        while(r < s.length()){
            // validate
            if(hmap.containsKey(s.charAt(r))){
                l=Math.max(l, hmap.get(s.charAt(r))+1); // l should not go beyond current l
                hmap.remove(s.charAt(r));
            }

            hmap.put(s.charAt(r), r);

            // save answer
            max = Math.max(max, (r-l)+1);

            // expand 
            r++;
        }

        return max;
    }
}