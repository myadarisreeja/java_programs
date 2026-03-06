package day5_medium_aps;

import java.util.Scanner;

public class CheckPalindromeArray {
	
	public static void check(int[] arr) {
		int i = 0;
        int j = arr.length - 1;
        boolean isPalindrome = true;

        while (i < j) {
            if (arr[i] != arr[j]) {
                isPalindrome = false;
                break;
            }
            i++;
            j--;
        }
		if(isPalindrome) System.out.println("is palindrome");
		else System.out.println("is not a palindrome");
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter size of array");
		int size=sc.nextInt();
		int[] arr=new int[size];
		System.out.println("enter elements");
		for(int i=0;i<size;i++) {
			arr[i]=sc.nextInt();
		}
		check(arr);
	}
}
