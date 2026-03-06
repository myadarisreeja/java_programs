package day4_medium_nps;

import java.util.Scanner;

public class SumEvenDigits {
	public static void sum(int n) {
		int temp=n,sum=0;
		while(temp!=0) {
			int rem=temp%10;
			if(rem%2==0) {
			sum=sum+rem;
			}
			temp=temp/10;
		}
		System.out.println("sum of digits:"+sum);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		sum(n);
	}
}
