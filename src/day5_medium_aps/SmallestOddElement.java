package day5_medium_aps;

import java.util.Arrays;
import java.util.Scanner;

public class SmallestOddElement {
	public static void smallest(int[] arr) {
		int min=Integer.MAX_VALUE;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]<min && arr[i]%2!=0) {
				min=arr[i];
			}
		}
		if(min==Integer.MAX_VALUE)System.out.println("no element is smallest odd ");
		else System.out.println("smallest odd element is: "+min);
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
		smallest(arr);
	}
}
