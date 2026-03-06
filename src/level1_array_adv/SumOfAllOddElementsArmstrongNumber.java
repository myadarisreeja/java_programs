package level1_array_adv;

import java.util.Scanner;

public class SumOfAllOddElementsArmstrongNumber {
	public static int sumOfOdd(int[] arr) {
		int sum=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]%2!=0) {
				sum+=arr[i];
			}
		}
		return sum;
	}
	public static int count(int num) {
		int temp=num;
		int count=0;
		while(temp!=0) {
			count++;
			temp=temp/10;
		}
		return count;
	}
	public static int power(int base,int exp) {
		int pow=1;
		for(int i=1;i<=exp;i++) {
			pow*=base;
		}
		return pow;
	}
	public static String isArmstrong(int num) {
		int noOfDigits=count(num);
		int temp=num;
		int sum=0;
		while(temp!=0) {
			int rem=temp%10;
			sum=sum+power(rem,noOfDigits);
			temp=temp/10;
		}
		return sum==num ? "is armstrong number":" not armstrong number";
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter size");
		int size=sc.nextInt();
		int arr[]=new int[size];
		System.out.println("enter elements");
		for(int i=0;i<size;i++) {
			arr[i]=sc.nextInt();
		}
		int num=sumOfOdd(arr);
		System.out.println(isArmstrong(num));
	}

}
