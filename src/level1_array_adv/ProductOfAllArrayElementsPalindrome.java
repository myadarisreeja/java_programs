package level1_array_adv;

import java.util.Scanner;

public class ProductOfAllArrayElementsPalindrome {
	public static int product(int arr[]) {
		int prod=1;
		for(int i=0;i<arr.length;i++) {
			prod*=arr[i];
		}
		return prod;
	}
	public static String isPalindrome(int n) {
		int temp=n;
		int rev=0;
		while(temp!=0) {
			rev=rev*10+temp%10;
			temp=temp/10;
		}
		return rev==n ? "is palindrome":" not palindrome";
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter size of array");
		int size=sc.nextInt();
		int arr[]=new int[size];
		System.out.println("enter array elements");
		for(int i=0;i<size;i++) {
			arr[i]=sc.nextInt();
		}
		int n=product(arr);
		System.out.println(isPalindrome(n));
	}

}
