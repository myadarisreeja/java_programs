package day1_number_programs;

import java.util.Scanner;

public class CubeOfNumber {
	public static String cube(int n) {
		int cube=n*n*n;
		return cube+" is the cube of "+n;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number");
		int n=sc.nextInt();
		System.out.println(cube(n));
	}
}
