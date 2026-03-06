package day2_array_programs;

import java.util.Scanner;

public class CopyElement {
	public static void copy(int[] arr) {
		for(int i=0;i<arr.length;i++) {
			int temp=arr[i];
			arr[i]=temp;
			System.out.print(arr[i]+" ");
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
		copy(arr);
	}

}
