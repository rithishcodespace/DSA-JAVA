// case1 -> total available gas >= total cost
// case2 -> valid starting point (gas > cost)
//          If we fail at station 2 after starting at station 0, can any station between 0 and 2 be a valid starting point?

class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int total_cost=0, total_gas=0;

        for(int i=0;i<gas.length;i++){
            total_cost += cost[i];
            total_gas += gas[i];
        }

        if(total_cost > total_gas)return -1; // invalid

        // find valid starting idx

        int startIdx = 0, fuelTank = 0;
        for(int i=0;i<gas.length;i++){
            int balance = gas[i] - cost[i];

            fuelTank += balance;

            if(fuelTank < 0){
                startIdx = i+1; // hope for next idx 
                fuelTank = 0; // start again
            }
        }

        return startIdx;
    }
}