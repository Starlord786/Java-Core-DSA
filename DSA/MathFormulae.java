package DSA;

import java.util.Scanner;

public class MathFormulae {

    public static void main (String[] args) {

        Scanner sc = new Scanner(System.in);

        int q =  sc.nextInt();

        for (int i = 0; i < q; i++) {

            int a = sc.nextInt();

            int b = sc.nextInt();

            int n = sc.nextInt();

            int current = a;

            int powerOfTwo = 1;

            for (int j = 0; j < n; j++) {

                current += powerOfTwo * b;

                if (j > 0) {

                    System.out.print(" ");

                }

                powerOfTwo *= 2;

                System.out.print(current);

            }

            System.out.println();

        }

        sc.close();


    }
    
}
