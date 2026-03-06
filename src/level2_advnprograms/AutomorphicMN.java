package level2_advnprograms;

import java.util.Scanner;

public class AutomorphicMN {
	public static boolean isAutomorphic(int n) {
		int square=n*n,temp=n,position=1;
		while(temp!=0) {
			position=position*10;
			temp=temp/10;
		}
		return square%position==n;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter m and n values");
		int m=sc.nextInt(),n=sc.nextInt();
		for(int i=m;i<=n;i++) {
			if(isAutomorphic(i)) {
				System.out.print(i+" ");
			}
		}
	}

}
