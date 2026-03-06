package day5_medium_aps;

import java.util.Scanner;

public class CountArrayElements {
	public static void count(int[] arr) {
		int count = 0;
        try {
            while (true) { 
                int temp = arr[count];
                count++;
            }
        } catch (ArrayIndexOutOfBoundsException e) {
            
        }

        System.out.println("Number of elements in array: " + count);
		
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter size of array");
		int size=sc.nextInt();
		int[] arr=new int[size];
		System.out.println("enter elements");
		for(int i=0;i<size;i++) {
			arr[i]=sc.nextInt();
		}
		count(arr);
	}
}
