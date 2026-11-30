package com.javafullstack;

import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;

public class CountFrequency {
    public static void main(String[] args){
        System.out.println(frequency("banana"));
    }
    static Map<Character , Integer> frequency(String text){
        Map<Character , Integer> frequency = new LinkedHashMap<>();
        for(int i = 0 ; i < text.length() ; i++){
            char ch = text.charAt(i);
            int currentCount = frequency.getOrDefault(ch , 0);
            frequency.put(ch , currentCount+1);
        }
        return frequency;
    }
}
//