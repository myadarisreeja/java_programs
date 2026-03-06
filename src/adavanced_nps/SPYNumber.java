package adavanced_nps;

import java.util.Scanner;

public class SPYNumber {
	public static void  spy(int n) {
		int temp=n;
		int product=1,sum=0;
		while(temp!=0) {
			int rem=temp%10;
			product*=rem;
			sum+=rem;
			temp=temp/10;
		}
		if(product==sum) {
		 System.out.println( n+" is spy number");
		}
		else {
			System.out.println( n+" is not spy number");
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter n value");
		int n=sc.nextInt();
		spy(n);
		
	}

}
