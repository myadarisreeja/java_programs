package adavanced_nps;

import java.util.Scanner;

public class MagicNumber {
	public static void magic(int n) {
		int temp=n;
		int sum=0;
		while(temp>9) {
			sum=0;
		while(temp!=0) {
			sum=sum+temp%10;
			temp=temp/10;
		}
		temp=sum;
		}
		if (temp == 1) {
            System.out.println(n + " is a Magic Number");
        } else {
            System.out.println(n + " is NOT a Magic Number");
        }
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter n value");
		int n=sc.nextInt();
		magic(n);
	}

}
