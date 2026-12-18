class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        //so basically we have to cut nums into subarrays so the total cost is as small as possible..
        //original formula for the ith subarray [l..r] is: (sum of nums[0..r] + k * i) * sum of cost[l..r]..
        //if we track BOTH starting index l AND subarray number i in DP, it becomes O(n^3) which gives TLE since n is 1000!!
        //big math trick to kick out 'i': split the formula into two parts -> (nums[0..r] * cost[l..r]) + (k * i * cost[l..r])..
        //now look at that second part across all subarrays: k*(1*C1 + 2*C2 + 3*C3) = k*((C1+C2+C3) + (C2+C3) + C3)!!
        //notice what (C1+C2+C3), (C2+C3), C3 actually are.. they are literally just the cost sum from each subarray's start l ALL THE WAY TO THE END (n-1)!!
        //so whenever we start a new subarray at l, we just add k * costSum(l..n-1) and we NEVER need to know 'i' anymore!! DP drops from O(n^3) straight to O(n^2) simple!!
        int n = nums.length;
        long[] prefNums = new long[n];
        long[] prefCost = new long[n];
        prefNums[0] = nums[0];
        prefCost[0] = cost[0];
        for (int i = 1; i < n; i++) {
            prefNums[i] = prefNums[i - 1] + nums[i]; //prefix sum of nums so we get sum(0..r) in O(1)
            prefCost[i] = prefCost[i - 1] + cost[i]; //prefix sum of cost so we get any range cost sum in O(1)
        }
        //dp[l] stores the min total cost to divide the leftover array starting from index l till the end
        long[] dp = new long[n + 1];
        dp[n] = 0; //base case: nothing left after index n-1 so 0 cost
        //fill from right to left becoz dp[l] needs future values dp[r + 1] to already be ready!
        for (int l = n - 1; l >= 0; l--) {
            long costBeforeL = (l > 0) ? prefCost[l - 1] : 0; //sum of cost[0..l-1].. 0 if l is at the very start
            long remCostSum = prefCost[n - 1] - costBeforeL; //sum of cost[l..n-1] (everything from l till end)
            long best = Long.MAX_VALUE; //use Long.MAX_VALUE not Integer.MAX_VALUE becoz total cost can be huge
            for (int r = l; r < n; r++) {
                long subCostSum = prefCost[r] - costBeforeL; //sum of cost[l..r] for this current piece
                long currCost = prefNums[r] * subCostSum + (long) k * remCostSum; //part 1 + simplified part 2 (no 'i' needed!)
                best = Math.min(best, currCost + dp[r + 1]); //current piece cost + best cost for rest starting at r+1
            }
            dp[l] = best;
        }
        return dp[0]; //best cost starting from index 0 (the whole array)
    }
}
/*
class Solution {
    //same exact math trick as bottom-up: k*(1*C1 + 2*C2 + 3*C3) = k*((C1+C2+C3) + (C2+C3) + C3)..
    //so for any subarray [l..r], cost is just: prefNums[r] * costSum(l..r) + k * costSum(l..n-1).. no subarray count 'i' needed!
    int n;
    long[] prefNums;
    long[] prefCost;
    long[] memo;
    public long minimumCost(int[] nums, int[] cost, int k) {
        n = nums.length;
        prefNums = new long[n];
        prefCost = new long[n];
        prefNums[0] = nums[0];
        prefCost[0] = cost[0];
        for (int i = 1; i < n; i++) {
            prefNums[i] = prefNums[i - 1] + nums[i];
            prefCost[i] = prefCost[i - 1] + cost[i];
        }
        memo = new long[n];
        Arrays.fill(memo, -1); //-1 means we havent solved starting from this index l yet
        return solve(0, k);
    }
    private long solve(int l, int k) {
        if (l == n) {
            return 0; //reached end of array, no elements left so 0 cost
        }
        if (memo[l] != -1) {
            return memo[l]; //already calculated best answer from index l before so reuse it
        }
        long costBeforeL = (l > 0) ? prefCost[l - 1] : 0; //sum of cost before l
        long remCostSum = prefCost[n - 1] - costBeforeL; //sum of cost from l till end of array
        long best = Long.MAX_VALUE;
        for (int r = l; r < n; r++) {
            long subCostSum = prefCost[r] - costBeforeL; //cost sum for current subarray [l..r]
            long currCost = prefNums[r] * subCostSum + (long) k * remCostSum; //simplified cost without needing subarray count i
            best = Math.min(best, currCost + solve(r + 1, k)); //try cutting after r and let recursion handle the rest
        }
        return memo[l] = best;
    }
}*/
