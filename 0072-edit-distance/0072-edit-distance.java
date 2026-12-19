class Solution {
    Integer[][] dp;
    public int minDistance(String word1, String word2) {
        dp = new Integer[word1.length()][word2.length()];
        return solve(0, 0, new StringBuilder(word1), new StringBuilder(word2));
    }
    public int solve(int idx1, int idx2, StringBuilder word1, StringBuilder word2){
        if(idx1 == word1.length()){
            return word2.length()-idx2;
        }
        if(idx2 == word2.length()){
            return word1.length()-idx1;
        }
        
        if(dp[idx1][idx2] != null)return dp[idx1][idx2];

        int insert = 0, delete = 0, replace = 0;

        if(word1.charAt(idx1) == word2.charAt(idx2)){
            return dp[idx1][idx2] = solve(idx1+1, idx2+1, word1, word2);
        }
        else{
            // insert
            insert = solve(idx1, idx2+1, word1, word2);

            // delete
            delete = solve(idx1+1, idx2, word1, word2);

            // replace
            replace = solve(idx1+1, idx2+1, word1, word2);
        }

        return dp[idx1][idx2] = Math.min(Math.min(insert, delete), replace)+1;
    }
}

