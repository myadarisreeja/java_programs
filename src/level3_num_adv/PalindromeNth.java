package level3_num_adv;

import java.util.Scanner;

public class PalindromeNth {
	public static boolean isPalindrome(int n) {
		int temp=n;
		int rev=0;
		while(temp!=0) {
			int rem=temp%10;
			rev=rev*10+rem;
			temp=temp/10;
		}
		return rev==n;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the number");
		int nth=sc.nextInt();
		int i=1;
		while(nth!=0) {
			if(isPalindrome(i)) nth--;
			if(nth!=0) i++;
		}
		System.out.println(i);
	}

}
