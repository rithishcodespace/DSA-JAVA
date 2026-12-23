class Solution {
    public int numberOfWeakCharacters(int[][] properties) {
        int count = 0;

        // desc
        Arrays.sort(properties, (a,b) -> {
            if(a[0] == b[0]){
                return a[1]-b[1];
            }
            return b[0]-a[0];
        });

        int max_d = Integer.MIN_VALUE;

        for(int i=0;i<properties.length;i++){
           if(properties[i][1] < max_d)count++;
            max_d = Math.max(max_d, properties[i][1]);
        }

        return count;
    }
}

// [3,6] -> [5,5] -> [6,3];

// [1,1] -> [1,2] -> [2,1] -> [2,2]

// [[10,7],[10,4],[7,10],[7,9],[7,5],[6,9]]