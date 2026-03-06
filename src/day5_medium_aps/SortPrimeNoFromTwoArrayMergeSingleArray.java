package day5_medium_aps;

import java.util.Arrays;
import java.util.Scanner;

public class SortPrimeNoFromTwoArrayMergeSingleArray {
	public static boolean isPrime(int n) {
		int count=0;
		for(int i=1;i<=n;i++) {
			if(n%i==0) {
				count++;
			}
		}
		return count==2;
	}
	public static int[] merge(int[] arr1,int[] arr2) {
		int[] arr3=new int[arr1.length+arr2.length];
		int index=0;
		for(int i=0;i<arr1.length;i++) {
			arr3[index++]=arr1[i];
		}
		
		for(int i=0;i<arr2.length;i++) {
			arr3[index++]=arr2[i];
		}
		System.out.println("merged array:"+Arrays.toString(arr3));
		return arr3;
	}
	public static int[] getSortedPrimes(int[] merged) {
        int[] temp = new int[merged.length];
        int index = 0;
        for (int i = 0; i < merged.length; i++) {
            if (isPrime(merged[i])) {
                temp[index++] = merged[i];
            }
        }
        int[] primesOnly = new int[index];
        for (int i = 0; i < index; i++) {
            primesOnly[i] = temp[i];
        }
       
        System.out.println("Sorted Prime Numbers: " + Arrays.toString(primesOnly));
        return primesOnly;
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
		int[] merged = merge(arr1, arr2);
		getSortedPrimes(merged);
	}
}
