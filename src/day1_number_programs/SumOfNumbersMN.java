package day1_number_programs;

import java.util.Scanner;

public class SumOfNumbersMN {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter number between m and n");
		int m=sc.nextInt(),n=sc.nextInt();
			int sum=0;
		 for(int i=m;i<=n;i++) { 
			 sum=sum+i;	
			 System.out.print(sum+" ");
			}
		}
		 

}
