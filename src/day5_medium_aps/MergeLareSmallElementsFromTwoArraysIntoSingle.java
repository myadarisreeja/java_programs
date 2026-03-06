package day5_medium_aps;

import java.util.Scanner;

public class MergeLareSmallElementsFromTwoArraysIntoSingle {
	public static int small(int[] arr) {
		int small = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < small) {
                small = arr[i];
            }
        }
        return small;
	}
	public static int large(int[] arr) {
		int large = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > large) {
                large = arr[i];
            }
        }
        return large;
	}
	
	public static int[] merge(int[] arr1,int[] arr2) {
		int small1=small(arr1);
		int large1=large(arr1);
		int small2=small(arr2);
		int large2=large(arr2);
		int[] merge= {small1,large1,small2,large2};
		System.out.println("merged array:");
		for(int i=0;i<merge.length;i++) {
			System.out.print(merge[i]+"  ");
		}
		return merge;
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter size of a array");
		int size_a=sc.nextInt();
		int[] arr1=new int[size_a];
		System.out.println("enter a array elements");
		for(int i=0;i<arr1.length;i++) {
			 arr1[i]=sc.nextInt();
		}
		
		System.out.println("enter size of b array");
		int size_b=sc.nextInt();
		int[] arr2=new int[size_b];
		System.out.println("enter b array elements");
		for(int i=0;i<arr2.length;i++) {
			 arr2[i]=sc.nextInt();
		}
		merge(arr1,arr2);
	}
}
