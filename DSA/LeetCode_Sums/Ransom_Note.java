package DSA.LeetCode_Sums;

import java.util.HashMap;
import java.util.Map;

public class Ransom_Note {

    public static boolean canConstruct(String ransomNote, String magazine) {

        Map <Character, Integer> seen = new HashMap<>();

        for (char c : magazine.toCharArray()) {

            seen.put(c, seen.getOrDefault(c, 0) + 1);

        }

        for (char c : ransomNote.toCharArray()) {

            int count = seen.getOrDefault(c, 0);

            if (count == 0) {

                return false;

            }

            seen.put(c, count - 1);

        }

        return true;

    }
    
    public static void main (String[] args) {

        String ransomNote = "aa";

        String magazine = "ab";

        System.out.println(canConstruct(ransomNote, magazine));

    }

}
