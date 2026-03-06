package day5_medium_aps;

import java.util.Arrays;
import java.util.Scanner;

public class RemoveMostRepeatedElements {
	 public static void removeMostRepeated(int[] arr) {
	        int maxCount = 0;
	        int mostRepeated = arr[0];
	        for (int i = 0; i < arr.length; i++) {
	            int count = 0;
	            for (int j = 0; j < arr.length; j++) {
	                if (arr[i] == arr[j]) {
	                    count++;
	                }
	            }
	            if (count > maxCount) {
	                maxCount = count;
	                mostRepeated = arr[i];
	            }
	        }
	        System.out.println("Most repeated element: " + mostRepeated + " (appeared " + maxCount + " times)");
	        System.out.print("Array after removing most repeated element: ");
	        boolean found = false;
	       
	        for(int i=1;i<=mostRepeated;i++) {
	            if (i != mostRepeated) {
	                System.out.print(i + " ");
	                found = true;
	            }
	        }
	        if (!found) {
	            System.out.print("All elements are same!");
	        }
	        System.out.println();
	    }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter size");
		int size=sc.nextInt();
		int arr[]=new int[size];
		System.out.println("enter array elements");
		for(int i=0;i<size;i++) {
			arr[i]=sc.nextInt();
		}
		System.out.println(Arrays.toString(arr));
		removeMostRepeated(arr);
	}

}
