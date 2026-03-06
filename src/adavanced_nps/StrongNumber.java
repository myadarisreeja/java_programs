package adavanced_nps;

import java.util.Scanner;

public class StrongNumber {
	public static int factorial(int rem) {
		int fact=1;
		for(int i=1;i<=rem;i++) {
			fact=fact*i;
		}
		return fact;
	}
	public static void strong(int n) {
		int temp=n;
		int sum=0;
		while(temp!=0) {
			int rem=temp%10;
			sum+=factorial(rem);
			temp=temp/10;
		}
		if(sum==n) {
			System.out.println(n+" is strong number");
		}
		else {
			System.out.println(n+" is not strong number");
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter n value");
		int n=sc.nextInt();
		strong(n);
	}

}
