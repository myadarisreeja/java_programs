package adavanced_nps;

import java.util.Scanner;

public class PalindromeNumber {
	public static String palindrome(int n) {
		int temp=n;
		int rev=0;
		while(temp!=0) {
			int rem=temp%10;
			rev=rev*10+rem;
			temp=temp/10;
		}
		return rev==n ? "is palindrome":"not palindrome";
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter n value");
		int n=sc.nextInt();
		System.out.println(palindrome(n));
	}

}
