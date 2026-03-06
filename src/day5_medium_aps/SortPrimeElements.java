package day5_medium_aps;

import java.util.Scanner;

public class SortPrimeElements {
	public static boolean isPrime(int num) {
		int count=0;
		for(int i=1;i<=num;i++) {
			if(num%i==0) {
				count++;
			}
		}
		return count==2;
	}
	public static void array(int[] arr) {
		boolean isFound=false;
		for(int i=0;i<arr.length;i++) {
			if(isPrime(arr[i])) {
				System.out.print(arr[i]+" ");
				isFound=true;
			}
		}
		if(!isFound) {
			System.out.println("their is no prime elements in array");
		}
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
		array(arr);
	}
}
