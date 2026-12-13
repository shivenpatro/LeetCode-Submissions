class Solution {
    public String replaceDigits(String s) {
        //normal String p = p + temp makes a brand new copy of the whole string every single time inside the loop which takes O(n^2) time..
        //StringBuilder just sticks each new letter directly at the end in O(1) without copying everything over and over.. so the whole loop runs in clean O(n) time!
        int n = s.length();
        StringBuilder sb = new StringBuilder(n); //giving size n right away so it already keeps exact space ready and doesnt have to resize later, power of stringbuilder over string hehehe
        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);//ismple shit of finding character at each index
            if (Character.isDigit(c)) { //no need to write == true since this already returns true or false
                char temp = (char) (s.charAt(i - 1) + (c - '0')); //take the letter right before this index, turn digit char like '3' into actual number 3 using (c - '0'), add them(them maltb s.charAt(i-1)  and this c-'0'...java automatically adds a integer to a character... and then we do explicit type  conversion) and convert back to char
                sb.append(temp); //stick the new shifted letter at the end
            } else {
                sb.append(c); //not a digit so just add the letter as it is
            }
        }
        return sb.toString(); //turn StringBuilder back into a normal String once the loop finishes
    }
}

/*class Solution {
    public String replaceDigits(String s) {
        int n = s.length();//find length
        String p = "";//define the final result string
        for(int i = 0;i < n;i++){
            char c = s.charAt(i);//finding each character
            if(Character.isDigit(c) == true){//chekcing if its a digit
                char temp = (char)(s.charAt(i-1) + (c - '0'));//now the main and most imp shit.. if its a number... we will check  the character just behind this index and add the value here and add that letter which comes at the xth value from prev letter..like a3 will become ad...so like that.. so we first find the character to be replaced, can be done in one line, we find the character at 1 behind index.. and then "c-'0'"... what this does is.. c - '0' gives you the actual int value, not a character literal. A char like '3' already has an ASCII value (51). Subtracting '0' (48) strips away the ASCII offset so you're left with the plain integer 3(51-48), so both sides become ints,({s.charAt(i-1)}  and  {c-'0'}) cuz in Java, whenever you do math (+ or -) with a char, Java automatically promotes it to an int using its ASCII value. so, finally that int is converted to character using explicit type conversion)

                p = p + temp;
            }
            else{
                p = p + c;//if not digit then just add the letter
            }
        }
        return p;
    }
}*/