package adavanced_nps;

import java.util.Scanner;

public class SunnyNumber {
	public static void sunny(int n) {
		int num=n+1;
		boolean isPerfectSquare=false;
		for(int i=1;i<=num;i++) {
			if(i*i==num) {
				isPerfectSquare=true;
				break;
			}
		}
		if (isPerfectSquare) {
            System.out.println(n + " is a Sunny Number");
        } else {
            System.out.println(n + " is NOT a Sunny Number");
        }	
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter n value");
		int n=sc.nextInt();
		sunny(n);
	}

}
