package miscellaneous_numberseries;

import java.util.Scanner;

public class CollatzSequence {
	public static void collatz(int n) {
		System.out.print(n+" ");
		while(n!=1) {
			if(n%2==0) {
				n=n/2;
			}
			else {
				n=3*n+1;
			}
			System.out.print(n+" ");
		}
	
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter n value");
		int n=sc.nextInt();
		collatz(n);
	}

}
