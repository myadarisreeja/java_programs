package day5_medium_aps;

import java.util.Arrays;
import java.util.Scanner;

public class LargestPrimeNumberInArray {
	public static int isPrime(int n) {
		int count=0;
		for(int i=1;i<=n;i++) {
			if(n%i==0) {
				count++;
			}
		}
		if(count==2)return n;
		return -1;
	}
	public static void largest(int[] arr) {
		int max=Integer.MIN_VALUE;
		for(int i=0;i<arr.length;i++) {
			if(isPrime(arr[i])>max) {
				max=isPrime(arr[i]);
			}
		}
		System.out.println("largest prime number is: "+max);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the size");
		int size=sc.nextInt();
		int arr	[]=new int[size];
		System.out.println("enter"+size+"elements");
		for(int i=0;i<size;i++) {
			arr[i]=sc.nextInt();
		}
		System.out.println(Arrays.toString(arr));
		largest(arr);
	}
}
