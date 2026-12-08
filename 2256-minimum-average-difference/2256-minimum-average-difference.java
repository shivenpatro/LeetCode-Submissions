class Solution {
    //so basically for this qun.. for  every index i, we split the array into two parts: left part (from 0 to i) and right part (from i+1 to end)..
    //we need the average of left part, average of right part (both normal integer division), and find the difference between them.. finally return the index that gives the smallest difference!
    //instead of running a loop every time to add left and right numbers (which takes O(n^2)), we just find the total sum of the whole array once at the start!
    //then while moving i from left to right, keep adding nums[i] into leftSum.. and rightSum is simply (totalSum - leftSum)!!
    //only small catch: when i reaches the very last element (n - 1), there are 0 numbers left on the right side.. dividing by 0 will crash so just set rightAvg = 0 directly there!
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long totalSum = 0; //use long becoz array values can be big and adding them all can easily overflow normal int
        for (int num : nums) {
            totalSum += num; //get full sum of the array once up front
        }
        long leftSum = 0;
        long minDiff = Long.MAX_VALUE;
        int ansIndex = -1;
        for (int i = 0; i < n; i++) {
            leftSum += nums[i]; //add current number into our running left side sum
            long rightSum = totalSum - leftSum; //whatever is left out of totalSum is the right side sum
            int n1 = i + 1; //count of numbers on the left side (0 to i)
            int n2 = n - n1; //count of numbers remaining on the right side
            long leftAvg = leftSum / n1; //left side average
            long rightAvg = (i == n - 1) ? 0 : (rightSum / n2); //at last index right side is empty so put 0 instead of dividing by 0
            long diff = Math.abs(leftAvg - rightAvg); //difference between both averages
            if (diff < minDiff) { //strictly < makes sure if two indexes tie, we automatically keep the smaller index!
                minDiff = diff;
                ansIndex = i;
            }
        }
        return ansIndex;
    }
}