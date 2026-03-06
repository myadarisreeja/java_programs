package level2_advnprograms;

import java.util.Scanner;

public class SunnyMN {
	public static boolean isSunny(int n) {
		int num=n+1;
		
		for(int i=1;i<=num;i++) {
			if(i*i==num) {
				return true;
			}
		}
		return false;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter m and n values");
		int m=sc.nextInt(),n=sc.nextInt();
		for(int i=m;i<=n;i++) {
			if(isSunny(i)) {
				System.out.print(i+" ");
			}
		}
	}

}
