package day5_medium_aps;

import java.util.Arrays;
import java.util.Scanner;

public class LargestEvenElement {
	public static void largest(int[] arr) {
		int max=Integer.MIN_VALUE;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>max && arr[i]%2==0) {
				max=arr[i];
			}
		}
		if (max == Integer.MIN_VALUE) {
            System.out.println("No even number found in the array.");
        } else {
            System.out.println("Largest even element: " + max);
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
		System.out.println(Arrays.toString(arr));
		largest(arr);
	}
}
