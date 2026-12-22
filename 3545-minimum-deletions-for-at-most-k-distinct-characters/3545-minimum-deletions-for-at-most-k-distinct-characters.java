class Solution {
    public int minDeletion(String s, int k) {
        //super easy qn, we jave a string of small letters and we want at most k different letters left in the end..
        //if there are too many different letters, we have to delete ALL copies of some letters to bring the count down to k..
        //obviously to do the fewest deletions, we should throw away the letters that show up the LEAST and keep the k letters that show up the MOST!!
        //since only 26 small letters exist, just count how many times each letter shows up in a size 26 array instead of a map..
        //then sort the array from smallest to biggest.. all the 0s (letters not in string) move to the front, and the k biggest counts sit at the very end..
        //now just add up everything BEFORE the last k spots! adding 0s changes nothing anyway, and adding the smaller counts gives the exact minimum deletions needed simple!!
        int[] freq = new int[26];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++; //count how many times each letter appears in s
        }
        Arrays.sort(freq); //sort counts from smallest to biggest so the k most frequent letters sit at the very end
        int deletions = 0;
        for (int i = 0; i < 26 - k; i++) {
            deletions += freq[i]; //skip the last k biggest counts (we keep those) and add up everything before them to delete
        }
        return deletions;
    }
}
