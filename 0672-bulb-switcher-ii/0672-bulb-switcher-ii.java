class Solution {
    public int flipLights(int n, int presses) {
        //for this qn, n bulbs start ON and we have 4 buttons: flip all, flip even, flip odd, and flip (1, 4, 7, 10..).. we have to press buttons exacty 'presses' times and count how many different final bulb patterns are possible..
        //brute force tries 4^presses combos which will easily TLE since presses can be 1000!!
        //so here is the big observation that shrinks the whole problem down to O(1):
        //1. order of pressing buttons doesnt matter, and pressing the same button twice cancels out completely!
        //2. if you check which buttons touch which bulb, after bulb 6 the exact same pattern repeats forever (bulb 7 acts just like bulb 1, bulb 8 like bulb 2, etc)..
        //3. even better, inside the first 6 bulbs: bulb 5 ALWAYS matches bulb 3, bulb 6 ALWAYS matches bulb 2, and bulb 4 is automatically fixed by bulbs 1, 2, 3 (XOR of them)..
        //so literally ONLY the first 3 bulbs decide the whole room!! whether n is 3 or 1000, the answer stays exacty the same (max 2^3 = 8 patterns ever possible)..
        n = Math.min(n, 3); //cap n at 3 becoz any bulbs after the 3rd one just follow the first 3 bulbs automatically
        if (presses == 0) {
            return 1; //zero presses means all bulbs stay ON, so only 1 starting state possible
        }
        if (presses == 1) {
            int[] ans = {2, 3, 4}; //for 1 press: 1 bulb -> 2 states, 2 bulbs -> 3 states, 3+ bulbs -> 4 states (each of the 4 buttons gives a different pattern)
            return ans[n - 1];
        }
        if (presses == 2) {
            int[] ans = {2, 4, 7}; //for 2 presses: 1 bulb -> 2 states, 2 bulbs -> all 4 states, 3+ bulbs -> 7 states (cant reach all 8 yet in just 2 presses)
            return ans[n - 1];
        }
        //for 3 or more presses we can reach every single possible state for the first n bulbs (2^n)
        int[] ans = {2, 4, 8}; //1 bulb -> 2, 2 bulbs -> 4, 3+ bulbs -> all 8 possible patterns
        return ans[n - 1];
    }
}
