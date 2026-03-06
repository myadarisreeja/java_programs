package day5_medium_aps;

import java.util.Scanner;

public class SumLastFourEven {
	public static int lastEven(int[] arr) {
		int count=0,sum=0;
		for (int i = arr.length - 1; i >= 0; i--) {
            if (arr[i] % 2 == 0) { 
                sum += arr[i];
                count++;
                if (count == 4)  
                    break;
            }
        }
		return sum;
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter size of a array");
		int size=sc.nextInt();
		int[] arr=new int[size];
		System.out.println("enter array elements");
		for(int i=0;i<arr.length;i++) {
			 arr[i]=sc.nextInt();
		}
		System.out.println("Sum of last four even numbers: " +lastEven(arr));
	}
}
