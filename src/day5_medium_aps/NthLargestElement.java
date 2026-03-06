package day5_medium_aps;

import java.util.Arrays;
import java.util.Scanner;

public class NthLargestElement {
	public static int nthLargestElement(int[] arr,int n) {
		
		for(int j=0;j<n;j++) {
			int max=Integer.MIN_VALUE;
			int index=-1;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>max) {
				max=arr[i];
				index=i;
			}
		}
		arr[index]=Integer.MIN_VALUE;
		if(j==n-1)return max;
	}
		return -1;
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter size of the array ");
		int size=sc.nextInt();
		int[] arr=new int[size];
		for(int i=0;i<size;i++) {
			arr[i]=sc.nextInt();
		}
		System.out.println(Arrays.toString(arr));
		System.out.println("Enter n value");
		int n=sc.nextInt();
		System.out.println(n+ " Largest Element is: "+nthLargestElement(arr,n));
	}

}
