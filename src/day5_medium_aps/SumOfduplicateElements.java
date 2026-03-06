package day5_medium_aps;

import java.util.Scanner;

public class SumOfduplicateElements {
	public static void duplicates(int[] arr) {
		boolean visited[]=new boolean[arr.length];
		int sum=0;
		for(int i=0;i<arr.length;i++) {
			if(!visited[i]) {
				int count=1;
				for(int j=i+1;j<arr.length;j++) {
					if(arr[i]==arr[j]) {
						visited[j]=true;
						count++;
					}
				}
				if(count>1) {
					System.out.println("duplicates elements are: "+arr[i]+" ");
					sum=sum+arr[i];
				}
				
			}
			
		}
		System.out.println();
		System.out.println("sum of duplicate elements: "+sum);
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
		duplicates(arr);
	}
}
