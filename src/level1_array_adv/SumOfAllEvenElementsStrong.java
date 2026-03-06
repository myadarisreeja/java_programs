package level1_array_adv;

import java.util.Scanner;

public class SumOfAllEvenElementsStrong {
	public static int sumOfEven(int[] arr) {
		int sum=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]%2==0) {
				sum+=arr[i];
			}
		}
		return sum;
	}
	public static int factorial(int rem) {
		int fact=1;
		for(int i=1;i<=rem;i++) {
			fact*=i;
		}
		return fact;
	}
	public static String isStrong(int n) {
		int temp=n;
		int sum=0;
		while(temp!=0) {
			int rem=temp%10;
			sum+=factorial(rem);
			temp=temp/10;
		}
		return sum==n ?"is strong number":"not strong number";
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter size of array");
		int size=sc.nextInt();
		int arr[]=new int[size];
		System.out.println("enter array elements");
		for(int i=0;i<size;i++) {
			arr[i]=sc.nextInt();
		}
		int n=sumOfEven(arr);
		System.out.println(isStrong(n));
	}

}

/*enter size of array
4
enter array elements
1 2 3 5
is strong number*/
