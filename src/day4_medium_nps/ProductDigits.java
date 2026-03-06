package day4_medium_nps;

import java.util.Scanner;

public class ProductDigits {
	public static void product(int n) {
		int temp=n,product=1;
		while(temp!=0) {
			int digit=temp%10;
			product=product*digit;
			temp=temp/10;
		}
		System.out.println("product of digits:"+product);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		product(n);
	}
}
