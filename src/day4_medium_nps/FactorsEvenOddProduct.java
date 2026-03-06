package day4_medium_nps;

import java.util.Scanner;

public class FactorsEvenOddProduct {

    public static void factors(int n) {
        int evenProduct = 1;
        int oddProduct = 1;

        for (int i = 1; i <= n / 2; i++) {
            if (n % i == 0) {
                if (i % 2 == 0) {
                    evenProduct *= i;
                } else {
                    oddProduct *= i;
                }
            }
        }

        // include n itself
        if (n % 2 == 0) {
            evenProduct *= n;
        } else {
            oddProduct *= n;
        }

        System.out.println("Product of odd factors: " + oddProduct);
        System.out.println("Product of even factors: " + evenProduct);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        factors(n);
        sc.close();
    }
}
