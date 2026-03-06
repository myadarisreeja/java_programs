package day5_medium_aps;

import java.util.Scanner;

public class SumAllEvenElements {
	public static void sum(int arr[]) {
		int sum=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]%2==0) {
			sum=sum+arr[i];
			}
		}
		System.out.println(" --> sum of given numbers: "+sum);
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
		sum(arr);
		
	}

}
