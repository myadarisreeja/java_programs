package day1_number_programs;

import java.util.Scanner;

public class FactorsOfNumber {
	public static void factors(int n) {
		int sum=0;
		for(int i=1;i<n;i++) {
			if(n%i==0) {
				sum=sum+i;
				System.out.println(sum);
			}
			
		}
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number");
		int n=sc.nextInt();
		factors(n);
	}
}
