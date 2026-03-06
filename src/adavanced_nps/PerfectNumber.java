package adavanced_nps;

import java.util.Scanner;

public class PerfectNumber {
	public static void perfect(int n) {
		int sum=0;
		for(int i=1;i<n;i++) {
			if(n%i==0) {
				sum=sum+i;
			}
		}
		if(sum==n) {
			System.out.println(n+" is perfect");
		}
		else {
			System.out.println(n+" is not perfect");
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter n value");
		int n=sc.nextInt();
		perfect(n);
	}

}
