import java.util.HashSet;

public class Solution {

    public static int numJewelsInStones(String jewels, String stones) {

        HashSet <Character> seen = new HashSet<>();


        for (int i = 0; i < jewels.length(); i++) {

            seen.add(jewels.charAt(i));

        }


        int count = 0;

        for (int i = 0; i < stones.length(); i++) {

            if (seen.contains(stones.charAt(i))) {

                count++;

            }

        }

        return count;

    }

    public static void main(String[] args) {
        
        String jewels = "z";

        String stones = "ZZ";

        System.out.println(numJewelsInStones(jewels, stones));

    }
}