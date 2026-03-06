package day5_medium_aps;

import java.util.Arrays;
import java.util.Scanner;

public class MergeEvenReverse {
	public static int[] merge(int[] arr1,int[] arr2) {
		int[] arr3=new int[arr1.length+arr2.length];
		int index = 0; 
        for (int i = 0; i < arr1.length; i++) {
            if (arr1[i] % 2 == 0) {
                arr3[index++] = arr1[i];
            }
        }
        for (int i = 0; i < arr2.length; i++) {
            if (arr2[i] % 2 == 0) {
                arr3[index++] = arr2[i];
            }
        }
        System.out.print("Merged Array (Even elements): ");
        for (int i = 0; i < index; i++) {
            System.out.print(arr3[i] + " ");
        }
        System.out.println();

        // Create a new array of exact size (optional but cleaner)
        int[] result = new int[index];
        for (int i = 0; i < index; i++) {
            result[i] = arr3[i];
        }

        return result;
	}
	public static void reverse(int[] arr3) {
		for(int i=arr3.length-1;i>=0;i--) {
			System.out.print(arr3[i]+" ");
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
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
		reverse(mergedArray);
	}
}
