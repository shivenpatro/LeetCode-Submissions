class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length();
        int a = 0;//too easy to need comments
        int b = n - 1;
        while(b>=a){
            if(s.charAt(a) == s.charAt(b)){
                return a;
            }
            a++;
            b--;
        }
        return -1;
    }
}