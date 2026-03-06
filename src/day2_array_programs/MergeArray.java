package day2_array_programs;

import java.util.Scanner;

public class MergeArray {
	public static void merge(int[] arr1,int[] arr2) {
		int[] arr3 =new int[arr1.length+arr2.length];
		for(int i=0;i<arr1.length;i++) {
			arr3[i]=arr1[i];
		}
		int index=arr1.length;
		for(int i=0;i<arr2.length;i++) {
			arr3[index++]=arr2[i];
		}
		for(int i=0;i<arr3.length;i++) {
			System.out.print(arr3[i]+" ");
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the size of a");
		int size_A=sc.nextInt();
		int arr1[]=new int[size_A];
		System.out.println("enter"+size_A+"elements");
		for(int i=0;i<size_A;i++) {
			arr1[i]=sc.nextInt();
		}
		System.out.println("enter the size of b");
		int size_B=sc.nextInt();
		int arr2[]=new int[size_B];
		System.out.println("enter"+size_B+"elements");
		for(int i=0;i<size_B;i++) {
			arr2[i]=sc.nextInt();
		}
		merge(arr1,arr2);
	}

}  

/*enter the size of a
4
enter4elements
1 2 3 4
enter the size of b
5
enter5elements
5 6 7 8 9
1 2 3 4 5 6 7 8 9 */