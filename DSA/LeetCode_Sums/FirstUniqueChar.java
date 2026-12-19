package DSA.LeetCode_Sums;

import java.util.Map;
import java.util.HashMap;

public class FirstUniqueChar {

    public static int firstUniqChar (String s) {

        Map <Character, Integer> seen = new HashMap<>();

        for (char c : s.toCharArray()) {

            seen.put(c, seen.getOrDefault(c, 0) + 1);

        }

        for (int i = 0; i < s.length(); i++) {

            if(seen.get(s.charAt(i)) == 1) {

                return i;

            }

        }

        return -1;

    }
    
    public static void main (String[] args) {

        String s = "loveleetcode";

        System.out.println(firstUniqChar(s));

    }

}
