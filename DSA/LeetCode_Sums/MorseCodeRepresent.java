package DSA.LeetCode_Sums;

import java.util.HashSet;
import java.util.Set;

public class MorseCodeRepresent {

    public static int uniqueMorseRepresentations(String[] words) {


        String[] morse = {".-","-...","-.-.","-..",".","..-.","--.","....","..",".---","-.-",".-..","--","-.","---",".--.","--.-",".-.","...","-","..-","...-",".--","-..-","-.--","--.."};


        Set<String> uniqueTransformations = new HashSet<>();


        for (String word : words) {

            StringBuilder sb = new StringBuilder();
            
            for (char c : word.toCharArray()) {


                sb.append(morse[c - 'a']);


            }
            
            uniqueTransformations.add(sb.toString());
        }

        return uniqueTransformations.size();

    }

    public static void main (String[] args) {

        String[] words = {"a"};

        System.out.println(uniqueMorseRepresentations(words));

    }

}
