package day4_medium_nps;

import java.util.Scanner;

public class LargestDigit {
	public static void largest(int n) {
		int temp=n;
		int max=0;
		while(temp!=0) {
			int digit=temp%10;
			
			if(digit>max) {
				max=digit;
			}
			temp=temp/10;
		}
		System.out.println("largest digit: "+max);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        largest(num);
	}

}
