package level2_advnprograms;

import java.util.Scanner;

public class PalindromeMN {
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
		System.out.println("enter m and n values");
		int m=sc.nextInt(),n=sc.nextInt();
		for(int i=m;i<=n;i++) {
			if(isPalindrome(i)) {
				System.out.print(i+" ");
			}
		}
	}

}
