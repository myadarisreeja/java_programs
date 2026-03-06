package day4_medium_nps;

import java.util.Scanner;

public class FactorsProduct {
	public static void factors(int n) {
		int factors=1;
		for(int i=1;i<n;i++) {
			if(n%i==0) {
				factors=i*factors;
			}
		}
		System.out.println("sum of factors: "+factors);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		factors(n);
	}
}
