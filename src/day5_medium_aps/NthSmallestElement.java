package day5_medium_aps;

import java.util.Arrays;
import java.util.Scanner;

public class NthSmallestElement {
	public static int nthSmallest(int[] arr,int n) {
		for(int j=0;j<n;j++) {
			int min=Integer.MAX_VALUE;
			int index=-1;
		for(int i=0;i<arr.length;i++) {	
			if(arr[i]<min) {
				min=arr[i];
				index=i;
			}
		}
			arr[index]=Integer.MAX_VALUE;
		if(j==n-1)return min;
		}
		return -1;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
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
		System.out.println(n+ " smallest Element is: "+nthSmallest(arr,n));
	}

}
