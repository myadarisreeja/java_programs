package level2_advnprograms;

import java.util.Scanner;

public class MagicMN {
	public static boolean isMagic(int n) {
		int temp=n;
		while(temp>9) {
		int sum=0;
		while(temp!=0) {
			int rem=temp%10;
			sum+=rem;
			temp=temp/10;
		}
		temp=sum;
		}
		return temp==1;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter m and n values");
		int m=sc.nextInt(),n=sc.nextInt();
		for(int i=m;i<=n;i++) {
			if(isMagic(i)) {
				System.out.print(i+" ");
			}
		}
	}

}
