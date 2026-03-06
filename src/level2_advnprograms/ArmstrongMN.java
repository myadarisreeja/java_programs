package level2_advnprograms;

import java.util.Scanner;

public class ArmstrongMN {
	public static int count(int n) {
		int count=0;
		while(n!=0) {
			count++;
			n=n/10;
		}
		return count;
	}
	public static int power(int base,int exp) {
		int pow=1;
		for(int i=1;i<=exp;i++) {
			pow=pow*base;
		}
		return pow;
	}
	public static boolean isArmstrong(int n) {
		int noOfDigits=count(n);
		int temp=n;
		int sum=0;
		while(temp!=0) {
			int rem=temp%10;
			sum=sum+power(rem,noOfDigits);
			temp=temp/10;
		}
		return sum==n;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter m and n values");
		int m=sc.nextInt(),n=sc.nextInt();
		for(int i=m;i<=n;i++) {
			if(isArmstrong(i)) {
				System.out.print(i+" ");
			}
		}
	}

}
