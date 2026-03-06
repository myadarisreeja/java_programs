package level2_advnprograms;

import java.util.Scanner;

public class TechMN {
	public static boolean isTech(int n) {
		int temp=n;
		int count=0;
		while(temp!=0) {
			count++;
			temp=temp/10;
		}
		if(count%2!=0) {
			return false;
		}
		
		int halfDigits=count/2;
		int divisor=1;
		for(int i=0;i<halfDigits;i++) {
			divisor=divisor*10;
		}
		int firstHalf=n%divisor;
		int secongHalf=n/divisor;
		int sum=firstHalf+secongHalf;
		int square=sum*sum;
		return square==n;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter m and n values");
		int m=sc.nextInt(),n=sc.nextInt();
		for(int i=m;i<=n;i++) {
			if(isTech(i)) {
				System.out.print(i+" ");
			}
		}
	}

}
