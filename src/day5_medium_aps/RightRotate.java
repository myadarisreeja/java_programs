package day5_medium_aps;

import java.util.Arrays;
import java.util.Scanner;

public class RightRotate {
	public static void rotate(int[] arr,int k) {
		int rotate[]=new int[arr.length];
		for(int i=0;i<arr.length;i++) {
		rotate[(i+k)%arr.length]=arr[i];
		}
		System.out.println("Array after right rotation: " + Arrays.toString(rotate));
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
		System.out.println("enter no.of rotations");
		int k=sc.nextInt();
		rotate(arr,k);
	}
}
