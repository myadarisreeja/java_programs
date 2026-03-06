package level2_advnprograms;

import java.util.Scanner;

public class StrongMN {
	public static int factorial(int rem) {
		int fact=1;
		for(int i=1;i<=rem;i++) {
			fact=fact*i;
		}
		return fact;
	}
	public static boolean isStrong(int n) {
		int temp=n;
		int sum=0;
		while(temp!=0) {
			int rem=temp%10;
			sum+=factorial(rem);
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
			if(isStrong(i)) {
				System.out.print(i+" ");
			}
		}
	}

}
