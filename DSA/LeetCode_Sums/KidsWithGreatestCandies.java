package DSA.LeetCode_Sums;

import java.util.List;

import java.util.ArrayList;

public class KidsWithGreatestCandies {

    public static List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {

        List <Boolean> greatestCandies = new ArrayList<>();

        int max = candies[0];

        for (int i : candies) {

            if (i > max) {

                max = i;

            }

        }

        for (int n : candies) {

            if ((n + extraCandies) >= max ) {

                greatestCandies.add(true);

            }

            else {

                greatestCandies.add(false);

            }

        }

        return greatestCandies;

        
    }
    
    public static void main (String[] args) {

        int[] candies = {12, 1, 12};

        int extraCandies = 10;

        System.out.println(kidsWithCandies(candies, extraCandies));

    }


}
