package adavanced_nps;

import java.util.Scanner;

public class HarshadNumber {
	public static void harshad(int n) {
		int temp=n;
		int sum=0;
		while(temp!=0) {
			sum+=temp%10;
			temp=temp/10;
		}
		if(n%sum==0) {
			System.out.println(n+" is a harshad number");
		}
		else {
			System.out.println(n+" is not a harshad number");
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter n value");
		int n=sc.nextInt();
		harshad(n);
	}

}
