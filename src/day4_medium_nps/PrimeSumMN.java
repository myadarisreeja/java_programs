package day4_medium_nps;

import java.util.Scanner;

public class PrimeSumMN {
	public static boolean  isprime(int n) {
		int count=0;
		for(int i=1;i<=n;i++) {
			if(n%i==0) {
				count++;
			}
		}
		
		return count==2;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int m=sc.nextInt(),n=sc.nextInt();
		int sum=0;
		for(int i=m;i<=n;i++) {
			if(isprime(i)) {
				sum=sum+i;
			}
		}
		System.out.println("sum of prime between m and n: "+sum);
	}

}
