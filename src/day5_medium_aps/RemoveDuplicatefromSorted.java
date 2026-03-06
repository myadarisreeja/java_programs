package day5_medium_aps;

import java.util.Scanner;

public class RemoveDuplicatefromSorted {
	public static void duplicate(int[] arr) {
		boolean visited[]=new boolean[arr.length];
		for(int i=0;i<arr.length;i++) {
			if(!visited[i]) {
				int count=0;
				for(int j=i;j<arr.length;j++) {
					if(arr[i]==arr[j]) {
						visited[j]=true;
						count++;
					}
				}
				if(count>=1) {
					System.out.print(arr[i]+" ");
				}
			}
		}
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
		duplicate(arr);
	}
	

}
