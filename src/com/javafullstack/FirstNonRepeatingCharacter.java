package com.javafullstack;

public class FirstNonRepeatingCharacter {
    public static void main(String [] args){
        System.out.println("first Unique character of swiss will be:"+firstUniqueChar("sswiss"));
    }
    static int firstUniqueChar(String s){
        int[] frequency = new int[26];
        for(int i = 0 ; i < s.length() ; i++){
            char letter = s.charAt(i);
            frequency[letter - 'a']++;
        }
        for(int i = 0 ; i < s.length() ; i++){
            char letter = s.charAt(i);
            if(frequency[letter - 'a'] == 1){
                return i;
            }
        }
        return -1;
    }
}
//“I use two passes. First I count every letter.
// Then I scan from left to right and return the first index where the letter’s count is one.
// If I reach the end, I return minus one. With lowercase English letters,
// the solution takes O(n) time and O(1) extra space.”