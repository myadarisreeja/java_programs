package day1_number_programs;

import java.util.Scanner;

public class CounttReverseOrder {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number");
		int n=sc.nextInt();
		int rev=0,count=0;
		while(n!=0) {
			rev=rev*10+n%10;
			count++;
			n=n/10;
		}
		System.out.print("reverse number:"+rev+" and count:"+count);
	}

}
