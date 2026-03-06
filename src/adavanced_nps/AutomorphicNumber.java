package adavanced_nps;

import java.util.Scanner;

public class AutomorphicNumber {
	public static void automorphic(int n) {
		int square=n*n,temp=n,position=1;
		while(temp!=0) {
			position=position*10;
			temp=temp/10;
		}
		if(square%position==n) {
			System.out.println(n+" is automorphic");
		}
		else {
			System.out.println(n+" is not automorphic");
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter n value");
		int n=sc.nextInt();
		automorphic(n);
	}

}
