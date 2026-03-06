package day1_number_programs;

import java.util.Scanner;

public class PrintExponentialValues {
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter base number");
		int base=sc.nextInt();
		System.out.println("enter exponential number");
		int exp=sc.nextInt();
		int pow=1;
		for(int i=1;i<=exp;i++) {
			pow=pow*base;
		}
		System.out.println(base+" power "+exp+" is: "+ pow);
	}

}
