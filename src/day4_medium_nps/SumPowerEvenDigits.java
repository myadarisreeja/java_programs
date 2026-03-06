package day4_medium_nps;

import java.util.Scanner;

public class SumPowerEvenDigits {
	public static int count(int n) {
		int count=0;
		while(n!=0) {
			count++;
			n=n/10;
		}
		return count;
	}
	public static void power(int n) {
		int temp=n,sum=0;
		while(temp!=0) {
			int digit=temp%10;
			if(digit%2==0) {
			int pow=1;
			for(int i=1;i<=count(n);i++) {
				pow=pow*digit;	
			}
			sum=sum+pow;
			System.out.println("power of "+digit+": "+pow);
			}
			temp=temp/10;
		}
		System.out.println(sum);
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		power(n);
	}
}
