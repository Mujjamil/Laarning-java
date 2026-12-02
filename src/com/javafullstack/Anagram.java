package com.javafullstack;

public class Anagram {
    public static void main(String[] args){
        System.out.println("The given Strings are Anagram is:"+isAnagram("listen","silent"));
    }
    static boolean isAnagram(String s , String t){
        if(s.length() != t.length()){
            return false;
        }
        int[] count = new int[26];
        for(int i = 0 ; i < s.length() ; i++){
            int index = s.charAt(i) - 'a';
            count[index]++;
        }
        for(int i = 0 ; i < t.length() ; i++) {
            int index = t.charAt(i) - 'a';
            count[index]--;

            if (count[index] < 0) {
                return false;
            }
        }

    return true;
    }
}
//i first compare the length. Then I count each letter in the first string using an array of size 26. As I scan the second
//string. I decrease each letter's count . if count goes below zero , the string aren't anagram then . This take time as O(n) and space will be O(1) extra space.