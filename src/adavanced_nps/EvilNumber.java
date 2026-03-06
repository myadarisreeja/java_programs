package adavanced_nps;

import java.util.Scanner;

public class EvilNumber {
	public static void isEvil(int n) {
		
		int count=0;
		int temp=n;
		while(temp!=0) {
			int rem=temp%2;
			if(rem==1) {
				count++;
			}
			temp=temp/2;
		}
		if(count%2==0) {
			System.out.println("evil number");
		}
		else {
			System.out.println("not evil number");
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter n value");
		int n=sc.nextInt();
		isEvil(n);
	}

}
