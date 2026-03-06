package level2_array_adv;

import java.util.Scanner;

public class StrictlyIncreasing {
	public static boolean canBeIncreasing(int[] arr) {
        int count = 0;
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] >= arr[i + 1]) {
                count++;
                if (count > 1) {
                    return false; 
                }
                if (i == 0 || arr[i - 1] < arr[i + 1]) {
   
                } else {
                    arr[i + 1] = arr[i];
                }
            }
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        boolean result = canBeIncreasing(arr);
        System.out.println(result);
    }
}
