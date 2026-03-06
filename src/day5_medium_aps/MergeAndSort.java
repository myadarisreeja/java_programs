package day5_medium_aps;

import java.util.Scanner;

public class MergeAndSort {
	public static int[] merge(int[] arr1,int[] arr2) {
		int[] arr3=new int[arr1.length+arr2.length];
		for(int i=0;i<arr1.length;i++) {
			arr3[i]=arr1[i];
		}
		int index=arr1.length;
		for(int i=0;i<arr2.length;i++) {
			arr3[index++]=arr2[i];
		}
		System.out.print("Merged Array: ");
        for (int val : arr3) {
            System.out.print(val + " ");
        }
        System.out.println(); // For next line
        
        return arr3;
	}
	public static void sort(int[] arr) {
		for (int i = 0; i < arr.length; i++) {
            for (int j = i+1; j < arr.length; j++) {
                if (arr[i] > arr[j]) {
                    // Swap
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
           
        }
		System.out.print("Sorted Array: ");
	    for (int val : arr) {
	        System.out.print(val + " ");
	    }  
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
		int[] mergedArray = merge(arr1, arr2);
		sort(mergedArray);
	}
}
