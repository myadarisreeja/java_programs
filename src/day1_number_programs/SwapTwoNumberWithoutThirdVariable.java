package day1_number_programs;

import java.util.Scanner;

public class SwapTwoNumberWithoutThirdVariable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter two numbers");
		int a=sc.nextInt(),b=sc.nextInt();
		System.out.println("before swap: a= "+a+" b="+b);
		a=a+b;
		b=a-b;
		a=a-b;
		System.out.println("after swap: a= "+a+" b="+b);
	}

}
