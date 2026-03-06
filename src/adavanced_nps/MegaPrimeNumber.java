package adavanced_nps;

import java.util.Scanner;

public class MegaPrimeNumber {
	public static boolean isPrime(int n) {
		int count=0;
		for(int i=1;i<=n;i++) {
			if(n%i==0) {
				count++;
			}
		}
		return count==2;
	}
	public static void megaPrime(int n) {
		if(isPrime(n)) {
			int temp=n;
			while(temp!=0) {
				int rem=temp%10;
				if(!isPrime(rem)) {
					System.out.println("mega prime"+rem);
				}
				temp=temp/10;
			}
			System.out.println("mega prime");
		}
		else {
			System.out.println("not mega prime");
		}
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter n value");
		int n=sc.nextInt();
		megaPrime(n);
	}

}
