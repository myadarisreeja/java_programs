package day5_medium_aps;

import java.util.Scanner;

public class MaxProductOfIntegers {
	public static void product(int[] arr) {
	int max1 = Integer.MIN_VALUE, max2 = Integer.MIN_VALUE;
    int min1 = Integer.MAX_VALUE, min2 = Integer.MAX_VALUE;
    for (int i = 0; i <arr.length; i++) {
        int num = arr[i];
        if (num > max1) {
            max2 = max1;
            max1 = num;
        } else if (num > max2) {
            max2 = num;
        }

        // Find two smallest numbers
        if (num < min1) {
            min2 = min1;
            min1 = num;
        } else if (num < min2) {
            min2 = num;
        }
    }

    int product1 = max1 * max2;
    int product2 = min1 * min2;
    int maxProduct;
    if (product1 > product2)
        maxProduct = product1;
    else
        maxProduct = product2;

    System.out.println("Maximum product of two integers: " + maxProduct);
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
		product(arr);
	}

}
