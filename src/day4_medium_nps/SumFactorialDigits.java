package day4_medium_nps;

import java.util.Scanner;

public class SumFactorialDigits {
	public static void factorial(int n) {
		int temp=n,sum=0;
		while(temp!=0) {
			int rem=temp%10;
			int fact=1;
			for(int i=1;i<=rem;i++) {
				fact=fact*i;
				sum=sum+fact;
			}
			
			temp=temp/10;
		}
		System.out.println("factorial of sum:"+sum);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		factorial(n);
	}
}
