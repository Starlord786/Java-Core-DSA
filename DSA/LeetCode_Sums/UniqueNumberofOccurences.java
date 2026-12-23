package DSA.LeetCode_Sums;

import java.util.Map;

import java.util.HashMap;

import java.util.Set;

import java.util.HashSet;

public class UniqueNumberofOccurences {

    public static boolean uniqueOccurences(int[] arr) {

        Map <Integer, Integer> map = new HashMap<>();

        for (int n : arr) {

            map.put(n, map.getOrDefault(n, 0) + 1);

        }

        Set <Integer> set = new HashSet<>();

        for (int count : map.values()) {

            if (!set.add(count)) {

                return false;

            }

        }

        return true;
        

    }

    public static void main(String[] args) {

        int[] arr = {1, 2};

        System.out.println(uniqueOccurences(arr));

    }
    
}
