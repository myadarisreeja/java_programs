package adavanced_nps;

import java.util.Scanner;

public class TwistedPrime {
	
	public static boolean isPrime(int n) {
		int count=0;
		for(int i=1;i<=n;i++) {
			if(n%i==0) {
				count++;
			}
		}
	return count==2;
	}
	public static void twisted(int n) {
		if(isPrime(n)) {
			int rev=0,temp=n;
			while(temp!=0) {
				rev=rev*10+temp%10;
				temp=temp/10;
			}
			if(rev==n) {
				System.out.println(n+" is a twisted prime");
			}
			else {
				System.out.println(n+" is not twisted but prime");
			}
		}
		else {
			System.out.println(n+" is not a prime");
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		twisted(n);
	}

}
