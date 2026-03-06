package day5_medium_aps;

import java.util.Scanner;

public class MultiplicationOfEvenElements {
	public static int multiplication(int[] arr) {
		int product=1;
		for(int i=0;i<=arr.length-1;i++) {
			if(arr[i]%2==0) {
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
		System.out.println(multiplication(arr));
		
	}
}
