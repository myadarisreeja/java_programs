package chapter2patterns;

import java.util.Scanner;

public class HollowSquareNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in); 
		System.out.println("enter n value");
		int n=sc.nextInt();
		for(int i=1;i<=n;i++) {
				if (i == 1 || i == 5) {
	                for (int j = 1; j <= 5; j++) {
	                    System.out.print(j);
	                }
	            } 
				else {
					System.out.print(1); 
	                for (int k = 1; k <= 5 - 2; k++) {
	                    System.out.print(" ");
	                }
	                System.out.print(5); 
	            }
				System.out.println();
				}
		}

}
