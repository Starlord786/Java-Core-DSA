package DSA.LeetCode_Sums;

import java.util.HashMap;
import java.util.Map;

public class ValidAnagram {

    public static boolean isAnagram(String s, String t) {

        Map <Character, Integer> seen = new HashMap<>();

        if (s.length() != t.length()) {

            return false;

        }


        for (char c : s.toCharArray()) {

            seen.put(c, seen.getOrDefault(c, 0) + 1);

        }

        for (char c : t.toCharArray()) {

            int count = seen.getOrDefault(c, 0);

            if(seen.containsKey(c)) {

                seen.put(c, count-1);

            }

            if (count == 0){

                return false;

            }


        }

        return true;


    }
    
    public static void main (String[] args) {

        String s = "rat";

        String t = "car";

        System.out.println(isAnagram(s, t));

    }

}
