class Solution {
    //for thiass... both s1 and s2 are encoded versions of some hidden original string where chunks of letters got replaced by their length (numbers like 12 or 123).. we just have to check if BOTH could have come from the same original string!
    //main trick is keeping 3 things: pointer i for s1, pointer j for s2, and a variable 'diff' that tracks how many extra unknown/blank letter spots are hanging right now..
    //our simple rule for diff: anything coming from s1 adds (+), anything coming from s2 subtracts (-)..
    //so diff > 0 means s1 has extra blank spots waiting -> s2 has to feed letters to fill them (diff - 1)..
    //diff < 0 means s2 has extra blank spots waiting -> s1 has to feed letters to fill them (diff + 1)..
    //diff == 0 means both sides are lined up right now -> so the current letters in s1 and s2 MUST match exacty!!
    //whenever we see digits, problem says max 3 digits can sit together (like 123), so we try all possible numbers we can form (1, 12, 123) using recursion..
    //why +1000 in memo? becoz diff can go from -999 to +999, and java arrays crash on negative indexes.. so adding 1000 shifts everything safely into 1..1999 inside a size 2001 array!!
    int n1, n2;
    Boolean[][][] memo; //using Boolean (capital B) so null means "not solved yet" and we dont have to manually fill -1
    public boolean possiblyEquals(String s1, String s2) {
        n1 = s1.length();
        n2 = s2.length();
        memo = new Boolean[n1 + 1][n2 + 1][2001];
        return solve(0, 0, 0, s1, s2);
    }
    private boolean solve(int i, int j, int diff, String s1, String s2) {
        if (i == n1 && j == n2) {
            return diff == 0; //both strings finished at the same time.. only valid if zero unmatched blank spots are left!
        }
        if (memo[i][j][diff + 1000] != null) {
            return memo[i][j][diff + 1000]; //already solved this exact state before, just return saved answer
        }
        //case 1: s1 has a digit at i.. try forming 1-digit, 2-digit, or 3-digit numbers and add them to diff
        if (i < n1 && Character.isDigit(s1.charAt(i))) {
            int num = 0;
            for (int k = i; k < n1 && k < i + 3 && Character.isDigit(s1.charAt(k)); k++) {
                num = num * 10 + (s1.charAt(k) - '0'); //build the number digit by digit (like 1 -> 12 -> 123)
                if (solve(k + 1, j, diff + num, s1, s2)) {
                    return memo[i][j][diff + 1000] = true; //found a working path!
                }
            }
            return memo[i][j][diff + 1000] = false; //none of the number splits worked from here so stop and cache false
        }
        //case 2: s2 has a digit at j.. exact same thing, try 1, 2, or 3 digit numbers and subtract from diff (becoz s2 is the minus side)
        if (j < n2 && Character.isDigit(s2.charAt(j))) {
            int num = 0;
            for (int k = j; k < n2 && k < j + 3 && Character.isDigit(s2.charAt(k)); k++) {
                num = num * 10 + (s2.charAt(k) - '0');
                if (solve(i, k + 1, diff - num, s1, s2)) {
                    return memo[i][j][diff + 1000] = true;
                }
            }
            return memo[i][j][diff + 1000] = false;
        }
        //case 3: diff > 0 means s1 has extra blank spots left.. so use 1 letter from s2 to fill 1 blank spot
        if (diff > 0 && j < n2) {
            if (solve(i, j + 1, diff - 1, s1, s2)) {
                return memo[i][j][diff + 1000] = true;
            }
        }
        //case 4: diff < 0 means s2 has extra blank spots left.. so use 1 letter from s1 to fill 1 blank spot
        if (diff < 0 && i < n1) {
            if (solve(i + 1, j, diff + 1, s1, s2)) {
                return memo[i][j][diff + 1000] = true;
            }
        }
        //case 5: diff == 0 means no blank spots left on either side.. both current letters must match exacty!
        if (diff == 0 && i < n1 && j < n2 && s1.charAt(i) == s2.charAt(j)) {
            if (solve(i + 1, j + 1, 0, s1, s2)) {
                return memo[i][j][diff + 1000] = true;
            }
        }
        return memo[i][j][diff + 1000] = false; //nothing matched so this state cant work
    }
}
