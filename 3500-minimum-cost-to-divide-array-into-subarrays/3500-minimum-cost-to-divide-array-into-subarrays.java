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
}
