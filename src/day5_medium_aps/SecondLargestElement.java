package day5_medium_aps;

import java.util.Arrays;
import java.util.Scanner;

public class SecondLargestElement {
	public static int largest(int[] arr) {
		int firstMax=Integer.MIN_VALUE,secondMax=Integer.MIN_VALUE;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>firstMax) {
				secondMax=firstMax;
				firstMax=arr[i];
			}
			else if(arr[i]>secondMax && arr[i]!=firstMax) {
				secondMax=arr[i];
			}
		}
		return secondMax;		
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
		System.out.println(largest(arr));
	}
}
