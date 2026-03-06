package day5_medium_aps;

import java.util.Arrays;
import java.util.Scanner;

public class SecondSmallestElements {
	public static int smallest(int[] arr) {
		int firstMin=Integer.MAX_VALUE,secondMin=Integer.MAX_VALUE;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]<firstMin) {
				secondMin=firstMin;
				firstMin=arr[i];
			}
			else if(arr[i]<secondMin && arr[i]!=firstMin) {
				secondMin=arr[i];
			}
		}
		return secondMin;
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
		System.out.println(smallest(arr));
	}
}
