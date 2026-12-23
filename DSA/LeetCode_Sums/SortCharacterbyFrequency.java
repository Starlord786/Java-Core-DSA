package DSA.LeetCode_Sums;

import java.util.Map;

import java.util.HashMap;

import java.util.List;

import java.util.ArrayList;

public class SortCharacterbyFrequency {

    public static String frequencySort(String s) {

        Map<Character, Integer> map = new HashMap<>();

        for (char ch : s.toCharArray()) {

            map.put(ch, map.getOrDefault(ch, 0) + 1);

        }

        List<Character> li = new ArrayList<>(map.keySet());

        li.sort((a, b) -> Integer.compare(map.get(b), map.get(a)));

        StringBuilder sb = new StringBuilder();

        for (char ch : li) {

            int freq = map.get(ch);

            for (int i = 0; i < freq; i++) {

                sb.append(ch);

            }
        }

        return sb.toString();

    }

    public static void main (String[] args) {

        String s = "cccaaa";

        System.out.println(frequencySort(s));

    }
    
}
