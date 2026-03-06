package day2_array_programs;

import java.util.Scanner;

public class CountElements {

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
		int count=0;
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i]+" ");
			count++;
		}
		System.out.println("count of elements: "+count);
	}

}
