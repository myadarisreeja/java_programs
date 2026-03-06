package day5_medium_aps;

import java.util.Scanner;

public class MultiplicationAllPrimes {
	public static boolean isPrime(int n) {
		int count=0;
		for(int i=1;i<=n;i++) {
			if(n%i==0) {
				count++;
			}
		}
		return count==2;
	}
	public static int Multiplication(int[] arr) {
		int product=1;
		for(int i=0;i<arr.length;i++) {
			if(isPrime(arr[i])) {
			product*=arr[i];
			}
		}
		return product;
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
		System.out.println(Multiplication(arr));
		
	}

}
