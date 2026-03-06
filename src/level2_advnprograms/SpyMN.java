package level2_advnprograms;

import java.util.Scanner;

public class SpyMN {
	public static boolean  isSpy(int n) {
		int temp=n;
		int product=1,sum=0;
		while(temp!=0) {
			int rem=temp%10;
			product*=rem;
			sum+=rem;
			temp=temp/10;
		}
		return product==sum;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter m and n values");
		int m=sc.nextInt(),n=sc.nextInt();
		for(int i=m;i<=n;i++) {
			if(isSpy(i)) {
				System.out.print(i+" ");
			}
		}
	}

}
