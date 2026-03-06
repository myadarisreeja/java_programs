package day1_number_programs;

import java.util.Scanner;

public class EvenOROdd {
	public static void evenOrOdd(int n) {
		if(n%2==0) {
			System.out.println(n+" is even number");
		}
		else {
			System.out.println(n+" is odd number");
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number");
		int n=sc.nextInt();
		evenOrOdd(n);
	}

}
