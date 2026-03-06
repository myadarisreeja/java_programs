package day3_string_programs;

import java.util.Scanner;

public class ReverseLeftTri {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number");
		int n=sc.nextInt();
		for(int i=1;i<=n;i++) {
			for(int j=i;j<=n;j++) {
				System.out.print("*"+" ");
			}
			System.out.println();
		}
	}

}
