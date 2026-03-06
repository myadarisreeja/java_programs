package level2_advnprograms;

import java.util.Scanner;

public class EvilMN {
	public static boolean isEvil(int n) {
		int count=0;
		int temp=n;
		while(temp!=0) {
			int rem=temp%2;
			if(rem==1) {
				count++;
			}
			temp=temp/2;
		}
		return count%2==0;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter m and n values");
		int m=sc.nextInt(),n=sc.nextInt();
		for(int i=m;i<=n;i++) {
			if(isEvil(i)) {
				System.out.print(i+" ");
			}
		}
	}

}
