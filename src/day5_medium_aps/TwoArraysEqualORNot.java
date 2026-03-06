package day5_medium_aps;

import java.util.Arrays;
import java.util.Scanner;

public class TwoArraysEqualORNot {
	public static void check(int[] arr1,int[] arr2) {
		if(arr1.length != arr2.length) {
            System.out.println("Arrays are NOT equal");
            return;
        }

        for(int i = 0; i < arr1.length; i++) {
            if(arr1[i] != arr2[i]) {
                System.out.println("Arrays are NOT equal");
                return;
            }
        }

        System.out.println("Arrays are EQUAL");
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
		System.out.println(Arrays.toString(arr1));
		
		System.out.println("enter size of b array");
		int size_b=sc.nextInt();
		int[] arr2=new int[size_b];
		System.out.println("enter b array elements");
		for(int i=0;i<arr2.length;i++) {
			 arr2[i]=sc.nextInt();
		}
		System.out.println(Arrays.toString(arr2));
		check(arr1,arr2);
	}
}
