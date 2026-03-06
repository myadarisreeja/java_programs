package day4_medium_nps;

import java.util.Scanner;

public class SmallestDigit {
	public static void smallest(int n) {
		int temp=n;
		int min=9;
		while(temp!=0) {
			int digit=temp%10;
			
			if(digit<min) {
				min=digit;
			}
			temp=temp/10;
		}
		System.out.println("largest digit: "+min);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        smallest(num);
	}
}
