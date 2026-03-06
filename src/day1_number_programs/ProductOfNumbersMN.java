package day1_number_programs;

import java.util.Scanner;

public class ProductOfNumbersMN {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter number between m and n");
		int m=sc.nextInt(),n=sc.nextInt();
			int product=1;
		 for(int i=m;i<=n;i++) { 
			 product=product*i;	
			 System.out.print(product+" ");
			}
	}

}
