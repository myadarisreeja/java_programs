package day4_medium_nps;

import java.util.Scanner;

public class NextPrime {
	public static boolean isprime(int n) {
		int count=0;
		for(int i=1;i<=n;i++) {
			if(n%i==0) {
				count++;
			}
		}
		return count==2;
	}
	public static int nextPrime(int n) {
		int next=n+1;
		while(true) {
			if(isprime(next))
				return next;
			next++;
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);
	        System.out.print("Enter a number: ");
	        int n = sc.nextInt();
	        System.out.println("The next prime number is: " + nextPrime(n));
	}

}
