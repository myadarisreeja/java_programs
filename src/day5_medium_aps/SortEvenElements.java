package day5_medium_aps;

import java.util.Scanner;

public class SortEvenElements {
	public static void even(int[] arr) {
		 int count = 0;
	        for(int i = 0; i < arr.length; i++) {
	            if(arr[i] % 2 == 0) {   // even number check
	                count++;
	            }
	        }

	        // Step 2: Store even elements in new array
	        int[] even = new int[count];
	        int index = 0;
	        for(int i = 0; i < arr.length; i++) {
	            if(arr[i] % 2 == 0) {
	                even[index++] = arr[i];
	            }
	        }

	        // Step 3: Sort the even array using Bubble Sort (using loops only)
	        for(int i = 0; i < even.length - 1; i++) {
	            for(int j = 0; j < even.length - 1 - i; j++) {
	                if(even[j] > even[j + 1]) {
	                    // swap
	                    int temp = even[j];
	                    even[j] = even[j + 1];
	                    even[j + 1] = temp;
	                }
	            }
	        }

	        // Step 4: Print sorted even elements
	        System.out.println("Sorted even elements:");
	        for(int x : even) {
	            System.out.print(x + " ");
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
		even(arr);
	}
}
