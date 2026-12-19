package DSA.LeetCode_Sums;

public class Summa {
    
    public static void main (String[] args) {

        String[] words = {"gin", "zen", "gig", "msg"};

        String[] morse = {".-","-...","-.-.","-..",".","..-.","--.","....","..",".---","-.-",".-..","--","-.","---",".--.","--.-",".-.","...","-","..-","...-",".--","-..-","-.--","--.."};

        StringBuilder sb = new StringBuilder();

        for (String word : words) {

            for (char c : word.toCharArray()) {

                if ( c >= 'a' && c <= 'z') {

                    sb.append(morse[c - 'a']);

                }

            }  

        }

        for (String more : morse) {

            System.out.println(more);

        }

    }
}
