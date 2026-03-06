package adavanced_nps;

import java.util.Scanner;

public class ArmstrongNumber {
	public static int count(int n) {
		int count=0;
		while(n!=0) {
			count++;
			n=n/10;
		}
		return count;
	}
	public static int power(int base,int exp) {
		int pow=1;
		for(int i=1;i<=exp;i++) {
			pow=pow*base;
		}
		return pow;
	}
	public static void armstrong(int n) {
		int noOfDigits=count(n);
		int temp=n;
		int sum=0;
		while(temp!=0) {
			int rem=temp%10;
			sum=sum+power(rem,noOfDigits);
			temp=temp/10;
		}
		if(sum==n) {
			System.out.println(n+" is armstrong number");
		}
		else {
			System.out.println(n+" is not armstrong number");
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter n value");
		int n=sc.nextInt();
		armstrong(n);
	}

}
