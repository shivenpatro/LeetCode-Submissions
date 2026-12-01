class Solution {
    //ugly number here is any positive number divisible by a OR b OR c.. and we need to find the nth ugly number..
    //n can go up to 10^9 so checking 1, 2, 3, 4 one by one will easily TLE!
    //notice one clean thing: as we pick a bigger number 'mid', the count of ugly numbers from 1 to mid only goes up or stays same (sorted nature).. and answer is guaranteed to be between 1 and 2 * 10^9.. so we just do binary search on the answer!!
    //now how do we count how many ugly numbers exist from 1 to mid in O(1)?
    //numbers divisible by a = mid / a.. by b = mid / b.. by c = mid / c..
    //if we just add (mid/a + mid/b + mid/c), numbers divisible by BOTH a and b (multiples of lcm(a, b)) got counted twice!! same for (b, c) and (a, c).. so subtract mid/lcm(a,b), mid/lcm(b,c), mid/lcm(a,c)!
    //wait one last thing!! what about numbers divisible by ALL THREE (multiples of lcm(a, b, c))? we added them 3 times in the first step, then subtracted them 3 times in the second step -> so they completely vanished!! so add mid/lcm(a, b, c) back once!! (normal venn diagram stuff)
    long ab, bc, ac, abc;
    public int nthUglyNumber(int n, int a, int b, int c) {
        ab = lcm(a, b); //precompute all lcms once in long so they dont overflow int
        bc = lcm(b, c);
        ac = lcm(a, c);
        abc = lcm(ab, c); //lcm of 3 numbers is just lcm(lcm(a, b), c)
        long l = 1;
        long r = 2_000_000_000L; //problem guarantees answer is at most 2 * 10^9
        long ans = r;
        while (l <= r) {
            long mid = l + (r - l) / 2;
            if (countUgly(mid, a, b, c) >= n) {
                ans = mid; //there are at least n ugly numbers up to mid.. save mid and try finding an even smaller valid number on left
                r = mid - 1;
            } else {
                l = mid + 1; //less than n ugly numbers so far, need to look at bigger numbers on right
            }
        }
        return (int) ans;
    }
    //counts how many numbers from 1 to num are divisible by a, b, or c using venn diagram formula
    private long countUgly(long num, long a, long b, long c) {
        return (num / a) + (num / b) + (num / c) - (num / ab) - (num / bc) - (num / ac) + (num / abc);
    }
    //normal gcd using remainders until b becomes 0
    private long gcd(long a, long b) {
        while (b != 0) {
            long temp = a % b;
            a = b;
            b = temp;
        }
        return a;
    }
    //lcm formula (a / gcd) * b.. dividing first keeps numbers smaller so long never overflows
    private long lcm(long a, long b) {
        return (a / gcd(a, b)) * b;
    }
}