package level2_array_adv;

import java.util.Arrays;
import java.util.Scanner;

public class AlternateHighLow {
	public static void rearrange(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] > arr[j]) {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        int left = 0;
        int right = arr.length - 1;
        int[] result = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            if (i % 2 == 0) {      
                result[i] = arr[left];
                left++;
            } else {              
                result[i] = arr[right];
                right--;
            }
        }
        for (int i = 0; i < arr.length; i++) {
            arr[i] = result[i];
        }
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
        rearrange(arr);
        System.out.println("Output: " + Arrays.toString(arr));
    }
}
