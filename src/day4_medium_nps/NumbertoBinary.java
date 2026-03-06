package day4_medium_nps;

import java.util.Scanner;

public class NumbertoBinary {
	public static void binary(int n) {
		String binary="";
		int temp=n;
		while(temp!=0) {
			int rem=temp%2;
			binary=rem+binary;
			temp=temp/2;
		}
		System.out.println(binary);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        binary(num);
	}

}
