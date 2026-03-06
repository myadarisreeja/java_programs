package day4_medium_nps;

import java.util.Scanner;

public class OddDigits {
	public static void odd(int n) {
		int temp=n;
		while(temp!=0) {
			int rem=temp%10;
			if(rem%2!=0) {
				System.out.println(rem);
			}
			temp=temp/10;
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		odd(n);
	}
}
