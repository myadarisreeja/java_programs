package day4_medium_nps;

import java.util.Scanner;

public class multiplication {
	public static void multiplication(int n,int multiply) {
		
		for(int i=1;i<=multiply;i++) {
			int product=n*i;
			System.out.println(n+"*"+i+"="+product);
		}
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt(),multiply=sc.nextInt();
		multiplication(n,multiply);
	}

}
