package level2_advnprograms;

import java.util.Scanner;

public class HarshadMN {
	public static boolean isHarshad(int n) {
		int temp=n;
		int sum=0;
		while(temp!=0) {
			int rem=temp%10;
			sum+=rem;
			temp=temp/10;
		}
		return n%sum==0;
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter m and n values");
		int m=sc.nextInt(),n=sc.nextInt();
		for(int i=m;i<=n;i++) {
			if(isHarshad(i)) {
				System.out.print(i+" ");
			}
		}

	}

}
