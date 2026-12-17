class Solution {
    public int longestArithmetic(int[] nums) {
        //now for this qn, we want the longest subarray where the gap between every two neighbors is the exact same (normal AP).. and we are allowed to change at most ONE number to anything we want!
        //there are only 2 ways changing one number can help us:
        //way 1: take any normal AP already sitting in the array and just change the number right before or right after it to extend its length by +1 (making sure it doesnt cross n)..
        //way 2: change a bad number nums[i] sitting in the middle so it bridges the left side and right side into one big AP!!
        int n = nums.length;
        int res = Math.min(n, 3); //any 2 numbers already form an AP, and changing 1 neighbor always gives at least length 3
        int len = 2;
        //part 1: find all normal existing APs and check (len + 1) for each
        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                len++; //same gap continues so AP grows by 1
            } else {
                len = 2; //gap broke so start fresh with the last 2 numbers
            }
            res = Math.max(res, Math.min(n, len + 1)); //we can always add +1 by changing an edge neighbor, just cap it at n
        }
        //part 2: try replacing each middle number nums[i] to connect left and right sides
        for (int i = 1; i + 1 < n; i++) {
            int gap = nums[i + 1] - nums[i - 1]; //total jump from left neighbor to right neighbor across nums[i]
            if (gap % 2 != 0) {
                continue; //if gap is odd, we cant split it into two equal whole-number steps d.. so impossible to bridge here (use != 0 so negative odd gaps work too!)
            }
            int d = gap / 2; //exact step size needed on both sides of nums[i]
            if (nums[i] == nums[i - 1] + d) {
                continue; //nums[i] already fits the AP properly, no need to replace it
            }
            //count how far left from (i - 1) keeps this exact same gap d
            int left = 1;
            for (int j = i - 1; j >= 1 && nums[j] - nums[j - 1] == d; j--) {
                left++;
            }
            //count how far right from (i + 1) keeps this exact same gap d
            int right = 1;
            for (int j = i + 1; j + 1 < n && nums[j + 1] - nums[j] == d; j++) {
                right++;
            }
            res = Math.max(res, left + 1 + right); //left side + our replaced nums[i] + right side
        }
        return res;
    }
}
