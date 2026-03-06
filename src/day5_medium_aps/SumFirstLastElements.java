package day5_medium_aps;

import java.util.Scanner;

public class SumFirstLastElements {
	public static void sum(int arr[],int size) {
		
			int sum=arr[0]+arr[size-1];
			System.out.println(" --> sum of given numbers: "+sum);
		
		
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
		sum(arr,size);
		
	}
}
