package level2_advnprograms;

import java.util.Scanner;

public class MegaPrimeMN {
	public static boolean isPrime(int n) {
		int count=0;
		for(int i=1;i<=n;i++) {
			if(n%i==0) {
				count++;
			}
		}
		return count==2;
	}
	public static boolean ismegaPrime(int n) {
		if(!isPrime(n)) {
			return false;
		}
			int temp=n;
			while(temp!=0) {
				int rem=temp%10;
				if(!isPrime(rem)) {
					return false;
				}
				temp=temp/10;
			}
		
		return true;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int m=sc.nextInt(),n=sc.nextInt();
		for(int i=m;i<=n;i++) {
			if(ismegaPrime(i)) {
				System.out.print(i+" ");
			}
		}
	}

}
