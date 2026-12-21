package DSA;

import java.util.ArrayList;
import java.util.List;

public class SecondLargest {

    public static int secondLargest (int[] arr) {

        List <Integer> seen = new ArrayList<>();

        int max = Integer.MIN_VALUE;

        for (int n : arr) {

             if (n > max) {

                max = n;

             }

             seen.add(n);

        }

        int sMax = Integer.MIN_VALUE;

        for (int n : arr) {

            if (n > sMax && n < max) {

                sMax = n;

            }

        }

        return sMax;

    }
    
    public static void main (String[] args) {

        int[] arr = {52, 35, 1, 10, 34, 1};

        System.out.println(secondLargest(arr));

    }

}
