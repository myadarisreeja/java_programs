package level2_array_adv;

import java.util.Scanner;

public class MissingNumber {
	public static int missing(int[] arr) {
		int totalNumbers = arr.length + 1;   
        int expectedSum = totalNumbers * (totalNumbers + 1) / 2;
        int actualSum = 0;
        for (int i = 0; i < arr.length; i++) {
            actualSum += arr[i];
        }
        int missing = expectedSum - actualSum;
       return missing;
    }
	
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size : ");
        int n = sc.nextInt();  
        int[] arr = new int[n];
        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
       System.out.println (missing(arr));
	}
}
