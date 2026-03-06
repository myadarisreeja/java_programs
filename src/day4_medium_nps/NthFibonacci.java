package day4_medium_nps;

import java.util.Scanner;

public class NthFibonacci {
	public static int fibonacci(int n) {
		int a=0,b=1;
		if(n==1) {
			return a;
		}
		else if(n==2){
			return b;
		}
		else {
			int sum=0;
			for(int i=1;i<=n;i++) {
				sum=a+b;
				a=b;
				b=sum;
			}
		}
		
		return a;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int output=fibonacci(n);
		System.out.println(output);
	}

}
