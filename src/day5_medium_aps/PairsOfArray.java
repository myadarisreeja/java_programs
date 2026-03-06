package day5_medium_aps;

import java.util.Scanner;

public class PairsOfArray {
	public static void pairs(int[] arr,int sum) {
		for(int i=0;i<arr.length;i++) {
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i]+arr[j]==sum) {
					System.out.println("pairs ("+arr[i]+" , "+arr[j]+" )= "+sum);
				}
			}
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter size of array");
		int size=sc.nextInt();
		int[] arr=new int[size];
		System.out.println("enter array elements");
		for(int i=0;i<size;i++) {
			arr[i]=sc.nextInt();
		}
		int sum=sc.nextInt();
		pairs(arr,sum);
	}

}
