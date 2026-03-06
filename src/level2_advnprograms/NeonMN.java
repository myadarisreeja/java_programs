package level2_advnprograms;

import java.util.Scanner;

public class NeonMN {
	public static boolean isNeon(int n) {
		int square=n*n;
		int temp=square;
		int sum=0;
		while(temp!=0) {
			sum+=temp%10;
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
			if(isNeon(i)) {
				System.out.print(i+" ");
			}
		}
	}

}
