class Solution {
    public String replaceDigits(String s) {
        int n = s.length();//find length
        String p = "";//define the final result string
        for(int i = 0;i < n;i++){
            char c = s.charAt(i);//finding each character
            if(Character.isDigit(c) == true){//chekcing if its a digit
                char temp = (char)(s.charAt(i-1) + (c - '0'));//now the main and most imp shit.. if its a number... we will check  the character just behind this index and add the value here and add that letter which comes at the xth value from prev letter..like a3 will become ad...so like that.. so we first find the character to be replaced, can be done in one line, we find the character at 1 behind index.. and then "c-'0'"... what this does is.. c here is a digit in form of character... we do this to make it ascii value equivalent.. and then both become character literals..(both as in  {s.charAt(i-1)} and {c-'0'}.. so both can get added.. and final one is converted to character using explicit type conversion)
                p = p + temp;
            }
            else{
                p = p + c;//if not digit then just add the letter
            }
        }
        return p;
    }
}