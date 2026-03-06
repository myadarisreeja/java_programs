package day5_medium_aps;

import java.util.Arrays;
import java.util.Scanner;

public class SortFirst2Elements_Last2Elements {
	public static void swap(int[] arr, int i, int j) {
		int temp=arr[i];
		arr[i]=arr[j];
		arr[j]=temp;
	}
	public static int[] elements(int[] arr) {
		for(int i=0;i<2;i++) {
			for(int j=i+1;j<2;j++) {
				if(arr[i]>arr[j]) {
					swap(arr,i,j);
				}
			}
		}
		for(int i=arr.length-2;i<=arr.length-1;i++) {
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i]>arr[j]) {
					swap(arr,i,j);
				}
			}
		}
		return arr;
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
		System.out.println(Arrays.toString(elements(arr)));
	}
}
