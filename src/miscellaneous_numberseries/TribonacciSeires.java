package miscellaneous_numberseries;

import java.util.Scanner;

public class TribonacciSeires {
	public static void tribonacci(int n) {
		int a=0;
		int b=1;
		int c=1;
		System.out.print(a+" "+b+" "+c+" ");
		for(int i=2;i<=n;i++) {
			int sum=a+b+c;
			System.out.print(sum+" ");
			a=b;
			b=c;
			c=sum;
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		tribonacci(n);
	}

}
