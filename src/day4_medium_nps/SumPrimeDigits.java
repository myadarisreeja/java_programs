package day4_medium_nps;

import java.util.Scanner;

public class SumPrimeDigits {
	public static void prime(int n) {
		int temp=n,sum=0;
		while(temp!=0) {
			int rem=temp%10;
			int count=0;
			for(int i=1;i<=rem;i++) {
				if(rem%i==0) {
					count++;
				}
			}
			if(count==2) {
				sum=sum+rem;
			}
			temp=temp/10;
		}
		System.out.println("sum of primme digits:"+sum);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		prime(n);
	}
}
