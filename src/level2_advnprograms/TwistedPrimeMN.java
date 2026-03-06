package level2_advnprograms;

import java.util.Scanner;

public class TwistedPrimeMN {
	
	public static boolean isPrime(int n) {
		int count=0;
		for(int i=1;i<=n;i++) {
			if(n%i==0) {
				count++;
			}
		}
	return count==2;
	}
	public static boolean isTwisted(int n) {
		if(isPrime(n)) {
			int rev=0,temp=n;
			while(temp!=0) {
				rev=rev*10+temp%10;
				temp=temp/10;
			}
			return rev==n;
		}
		return false;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int m=sc.nextInt(),n=sc.nextInt();
		for(int i=m;i<=n;i++) {
			if(isTwisted(i)) {
				System.out.print(i+" ");
			}
		}
	}

}
