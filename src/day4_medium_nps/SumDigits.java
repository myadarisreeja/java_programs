package day4_medium_nps;

import java.util.Scanner;

public class SumDigits {
	public static void sum(int n) {
		int temp=n,sum=0;
		while(temp!=0) {
			
			sum=sum+temp%10;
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
