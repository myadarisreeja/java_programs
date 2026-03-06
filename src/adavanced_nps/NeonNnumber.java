package adavanced_nps;

import java.util.Scanner;

public class NeonNnumber {
	public static void neon(int n) {
		int square=n*n;
		int temp=square;
		int sum=0;
		while(temp!=0) {
			sum+=temp%10;
			temp=temp/10;
		}
		if(sum==n) {
			System.out.println(n+" is neon number");
		}
		else {
			System.out.println(n+" is not neon number");
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter n value");
		int n=sc.nextInt();
		neon(n);
	}

}
