package day4_medium_nps;

import java.util.Scanner;

public class LCM {
	public static void lcm(int a,int b) {
		int hcf=1;
		for(int i=1;i<=a&&i<=b;i++)
		{
			if(a%i==0 && b%i==0) {
				hcf=i;
			}
		}
		int LCM=(a*b)/hcf;
		System.out.println(LCM);
		}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int a = sc.nextInt();
        System.out.print("Enter b number: ");
        int b = sc.nextInt();
        lcm(a,b);
	}
}
