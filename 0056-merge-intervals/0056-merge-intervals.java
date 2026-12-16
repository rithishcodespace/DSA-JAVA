// x2 <= y1
// used stack to store previous 

class Solution {
    public int[][] merge(int[][] intervals) {
        Stack<int[]> stack = new Stack<>();

        Arrays.sort(intervals, (a,b) -> a[0]-b[0]);

        for(int[] curr : intervals){
            if(!stack.isEmpty()){
                int[] prev = stack.peek();

                if(curr[0] <= prev[1]){
                    int start = Math.min(curr[0], prev[0]);
                    int end = Math.max(curr[1], prev[1]);

                    stack.pop();
                    stack.push(new int[]{start, end});
                }
                else{
                    stack.push(curr);
                }

            }
            else stack.push(curr);
        }

        int idx=0;
        int[][] result = new int[stack.size()][2];
        for(int[] arr : stack){
            result[idx++] = arr;
        }

        return result;
    }
}