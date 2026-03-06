package day5_medium_aps;

import java.util.Scanner;

public class SortPositiveElements {
	public static void positive(int[] arr) {
		int count = 0;
	    for(int i = 0; i < arr.length; i++) {
	        if(arr[i] > 0) count++;
	    }

	    int[] pos = new int[count];
	    int index = 0;
	    for(int i = 0; i < arr.length; i++) {
	        if(arr[i] > 0) pos[index++] = arr[i];
	    }

	    // sort using for loops
	    for(int i = 0; i < pos.length - 1; i++) {
	        for(int j = 0; j < pos.length - 1 - i; j++) {
	            if(pos[j] > pos[j+1]) {   // swapping
	                int temp = pos[j];
	                pos[j] = pos[j+1];
	                pos[j+1] = temp;
	            }
	        }
	    }

	    System.out.println("Sorted positive elements:");
	    for(int x : pos) {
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
		positive(arr);
	}
}
