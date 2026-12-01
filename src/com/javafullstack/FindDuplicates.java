package com.javafullstack;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class FindDuplicates {
    public static void main(String[] args){
        System.out.println(findDuplicates("banana"));
    }
    static List<Character> findDuplicates(String text){
        Map<Character , Integer> frequency = new LinkedHashMap<>();
        for(int i = 0 ; i < text.length() ; i++){
            char ch = text.charAt(i);
            frequency.put(ch , frequency.getOrDefault(ch , 0)+1);
        }
        List<Character> duplicates = new ArrayList<>();
        for(Map.Entry<Character,Integer> entry : frequency.entrySet()){
            if(entry.getValue() > 1){
                duplicates.add(entry.getKey());
            }
        }
        return duplicates;
    }
}
//“I count each character using a LinkedHashMap so I can preserve first-appearance order.
// Then I iterate through the map and add each character whose count is greater than one.
// The expected time is O(n), and the map uses O(k) extra space, where k is the number of distinct characters.”
