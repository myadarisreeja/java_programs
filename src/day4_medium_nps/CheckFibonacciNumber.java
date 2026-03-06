package day4_medium_nps;

import java.util.Scanner;

public class CheckFibonacciNumber {
	public static boolean isFibonacci(int n) {
        if (n == 0 || n == 1)
            return true; 

        int a = 0, b = 1, sum = a + b;

        while (sum <= n) {
            if (sum == n)
                return true; 
            a = b;
            b = sum;
            sum = a + b;
        }
        return false; 
    }

  
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        if (isFibonacci(num))
            System.out.println(num + " is a Fibonacci number.");
        else
            System.out.println(num + " is NOT a Fibonacci number.");

    }
}
