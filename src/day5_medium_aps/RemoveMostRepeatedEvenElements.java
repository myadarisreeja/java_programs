package day5_medium_aps;

import java.util.Scanner;

public class RemoveMostRepeatedEvenElements {
	public static void remove(int[] arr) {
        boolean visited[] = new boolean[arr.length];
        int maxCount = 0;
        int mostRepeatedEven = -1;

        // Step 1: Find the most repeated even number
        for (int i = 0; i < arr.length; i++) {
            if (!visited[i] && arr[i] % 2 == 0) {
                int count = 0;
                for (int j = i; j < arr.length; j++) {
                    if (arr[i] == arr[j]) {
                        visited[j] = true;
                        count++;
                    }
                }
                if (count > maxCount) {
                    maxCount = count;
                    mostRepeatedEven = arr[i];
                }
            }
        }

        // Step 2: Print array without that most repeated even element
        System.out.println("Most repeated even element = " + mostRepeatedEven);
        System.out.print("Array after removal: ");
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != mostRepeatedEven) {
                System.out.print(arr[i] + " ");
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
		remove(arr);
	}
}
