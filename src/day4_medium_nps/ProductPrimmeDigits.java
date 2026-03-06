package day4_medium_nps;

import java.util.Scanner;

public class ProductPrimmeDigits {
	public static void prime(int n) {
		int temp=n,product=1;
		while(temp!=0) {
			int rem=temp%10;
			int count=0;
			for(int i=1;i<=rem;i++) {
				if(rem%i==0) {
					count++;
				}
			}
			if(count==2) {
				product=product*rem;
			}
			temp=temp/10;
		}
		System.out.println("product of primme digits:"+product);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		prime(n);
	}
}
