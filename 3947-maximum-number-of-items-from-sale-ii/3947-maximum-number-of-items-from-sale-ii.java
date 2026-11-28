class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        //so basically every time we buy an item i, we get that item itself + at most 1 free copy of some other item j whose factor is divisible by item i's factor..
        //also for each pair (i, j) we can get j free from i only ONCE.. so if item i divides 3 other items, buying i can give us a "2 copies per buy" deal at most 3 times.. after that buying i only gives 1 copy!
        //so only 2 types of buys exist: either we get 2 copies (the item + 1 free item) or just 1 copy (the item alone)..
        //greedy idea is simple: grab the cheapest 2-copy deals first to maximize items, then spend whatever money is left on the cheapest single item in the whole list!
        //only big catch: what if a 2-copy item costs 10, while the cheapest item costs 4? buying the cheapest item TWICE gives 2 copies for just 8 instead of 10!! so we ONLY take a 2-copy deal if its price is strictly less than (2 * cheapest)!
        int n = items.length;
        int[] freq = new int[n + 1]; //counts how many items have each factor value (factors go from 1 to n)
        long cheapest = Long.MAX_VALUE;
        for (int[] item : items) {
            freq[item[0]]++;
            cheapest = Math.min(cheapest, item[1]); //find the cheapest item price right here
        }
        //now for every factor f, we need to know how many items have factor f, 2f, 3f, 4f... up to n
        //this nested loop looks like O(n^2) but becoz k jumps by +f every time (n + n/2 + n/3 + ...), total work is only O(n log n)!
        int[] factorSum = new int[n + 1];
        for (int f = 1; f <= n; f++) {
            if (freq[f] == 0) {
                continue; //no item even has this factor so skip it
            }
            for (int k = f; k <= n; k += f) {
                factorSum[f] += freq[k]; //add counts of all multiples of f
            }
        }
        //collect all items that can give 2-copy deals AND are actually cheaper than buying the cheapest item twice
        List<int[]> deals = new ArrayList<>();
        for (int[] item : items) {
            int factor = item[0];
            int price = item[1];
            int freeCount = factorSum[factor] - 1; //-1 becoz an item cant give itself as a free copy (i != j)
            if (freeCount > 0 && price < 2L * cheapest) { //use 2L so 2 * cheapest doesnt overflow int
                deals.add(new int[]{price, freeCount}); //store {price, how many times this item can give a 2-copy deal}
            }
        }
        //sort the 2-copy deals by price so we always use up the cheapest ones first
        deals.sort((a, b) -> Integer.compare(a[0], b[0]));
        long remBudget = budget;
        long totalItems = 0;
        for (int[] deal : deals) {
            int price = deal[0];
            int freeCount = deal[1];
            long canBuy = Math.min(remBudget / price, freeCount); //cant buy more than our money allows OR more than available free copies
            remBudget -= canBuy * price; //deduct spent money
            totalItems += canBuy * 2; //each buy here gives 2 items (1 bought + 1 free)
        }
        //whatever leftover money remains, just buy as many copies of the single cheapest item as possible
        totalItems += remBudget / cheapest;
        return (int) totalItems;
    }
}