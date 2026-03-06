package day1_number_programs;

import java.util.Scanner;

public class ProductReverseDigits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number");
		int n=sc.nextInt();
		int rev=0,product=1;
		while(n!=0) {
			int rem=n%10;
			rev=rev*10+rem;
			product=product*rem;
			n=n/10;
		}
		System.out.print("reverse number:"+rev+" and product:"+product);
	}

}
