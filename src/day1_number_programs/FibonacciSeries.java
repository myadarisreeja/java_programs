package day1_number_programs;

import java.util.Scanner;

public class FibonacciSeries {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number");
		int n=sc.nextInt();
		int a=0,b=1;
		for(int i=1;i<=n;i++) {
			System.out.print(a+" ");
			int sum=a+b;
			a=b;
			b=sum;		
		}
	}

}
