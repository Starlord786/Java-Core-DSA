package DSA.LeetCode_Sums;

import java.util.Map;
import java.util.HashMap;

import java.util.Set;
import java.util.HashSet;

public class IsomorphicStrings {

    public static boolean isIsomorphic(String s, String t) {


        if (s.length() != t.length()) {

            return false;

        }

        Map <Character, Character> map = new HashMap<>();

        Set <Character> usedChar = new HashSet<>();
        

        for (int i = 0; i < s.length(); i++) {

            char charS = s.charAt(i);

            char charT = t.charAt(i);

            if (map.containsKey(charS)) {

                if( map.get(charS) != charT) {

                    return false;

                }

            } 

            else {

                if (usedChar.contains(charT)) {

                    return false;

                }

                map.put(charS, charT);

                usedChar.add(charT);

            }

        }

        return true;

    }
    
    public static void main (String[] args) {

        String s = "foo";

        String t = "bar";

        System.out.println(isIsomorphic(s, t));

    }

}
