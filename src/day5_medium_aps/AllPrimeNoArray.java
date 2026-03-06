package day5_medium_aps;

import java.util.Arrays;
import java.util.Scanner;

public class AllPrimeNoArray {
	public static boolean isPrime(int n) {
		int count=0;
		for(int i=1;i<=n;i++) {
			if(n%i==0) {
				count++;
			}
		}
		return count==2;
	}
	
	public static void check(int[] arr) {
		System.out.print("prime elements are: ");
		for(int i=0;i<arr.length;i++) {
			if(isPrime(arr[i])) {
			System.out.print(arr[i]+" ");
			}
		}
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter size of a array");
		int size=sc.nextInt();
		int[] arr=new int[size];
		System.out.println("enter array elements");
		for(int i=0;i<arr.length;i++) {
			 arr[i]=sc.nextInt();
		}
		check(arr);
	}
}
