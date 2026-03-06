package day5_medium_aps;

import java.util.Scanner;

public class MultiplicationLastElements {
	public static int multiplication(int[] arr,int size) {
		int product=arr[size-2]*arr[size-1];
		if(product%2==0)
		return product;
		else
			return -1;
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
		System.out.println(multiplication(arr,size));
		
	}
}
