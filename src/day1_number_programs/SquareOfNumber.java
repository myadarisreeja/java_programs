package day1_number_programs;

import java.util.Scanner;

public class SquareOfNumber {
	public static String square(int n) {
		int square=n*n;
		return square+" is the square of "+n;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number");
		int n=sc.nextInt();
		System.out.println(square(n));
	}

}
