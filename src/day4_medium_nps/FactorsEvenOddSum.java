package day4_medium_nps;

import java.util.Scanner;

public class FactorsEvenOddSum {
	 public static void factors(int n) {
	        int evenSum = 0;
	        int oddSum = 0;

	        for(int i = 1; i <=n; i++) {  
	            if(n % i == 0) {
	                if(i % 2 == 0) {
	                    evenSum += i;
	                } else {
	                    oddSum += i;
	                }
	            }
	        }
	        if(n % 2 == 0) {
	            evenSum += n;
	        } else {
	            oddSum += n;
	        }

	        System.out.println("Sum of odd factors: " + oddSum);
	        System.out.println("Sum of even factors: " + evenSum);
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        int n = sc.nextInt();
	        factors(n);
	    }
}
