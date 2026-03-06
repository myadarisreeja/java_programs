package day5_medium_aps;

import java.util.Scanner;

public class FirstNonRepeated {
	public static void nonRepeated(int[] arr) {
		int firstNonRepeated=-1;
		
		for(int i=0;i<arr.length;i++) {
			boolean isRepeated=false;
			for(int j=0;j<arr.length;j++) {
				if(i!=j && arr[i]==arr[j]) {
					isRepeated=true;
					break;
				}
			}
			if(!isRepeated) {
				firstNonRepeated=arr[i];
				break;
			}
		}
		if(firstNonRepeated !=-1) {
			System.out.println("first non repeating element: "+firstNonRepeated);
		}
		else {
			System.out.println("no elements first repeated");
		}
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
		nonRepeated(arr);
	}

}
