package day4_medium_nps;

import java.util.Scanner;

public class FactorialEvenDigits {
	public static void factorial(int n) {
		int temp=n;
		while(temp!=0) {
			int rem=temp%10;
			if(rem%2==0) {
			int fact=1;
			for(int i=1;i<=rem;i++) {
				fact=fact*i;
			}
			System.out.println("factorial of "+rem+":"+fact);
			}
			temp=temp/10;
		}
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		factorial(n);
	}
}
