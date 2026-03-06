package day5_medium_aps;


import java.util.Scanner;

public class PrefixSumArray {
	public static void prefix(int[] arr) {
        int prefix = 0;  // start from 0

        for(int i = 0; i < arr.length; i++) {
            prefix = prefix + arr[i];  // add current element
            System.out.println("Prefix sum at index " + i + " = " + prefix);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter size of array:");
        int size = sc.nextInt();

        int[] arr = new int[size];
        System.out.println("Enter " + size + " elements:");
        for(int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }

        prefix(arr);
    }
}
/*Input Array:
arr = [2, 4, 6, 8, 10]

Prefix Sum Calculation:

First element → 2

Second element → 2 + 4 = 6

Third element → 2 + 4 + 6 = 12

Fourth element → 2 + 4 + 6 + 8 = 20

Fifth element → 2 + 4 + 6 + 8 + 10 = 30

Output (Prefix Sum Array):
[2, 6, 12, 20, 30]*/