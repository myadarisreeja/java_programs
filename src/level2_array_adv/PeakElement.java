package level2_array_adv;

import java.util.Scanner;

public class PeakElement {
	public static int findPeak(int[] arr) {
        int low = 0;
        int high = arr.length - 1;

        while (low < high) {
            int mid = (low + high) / 2;

            if (arr[mid] < arr[mid + 1]) {
                // Peak is on the right
                low = mid + 1;
            } else {
                // Peak is on the left or mid
                high = mid;
            }
        }

        return arr[low];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int peak = findPeak(arr);
        System.out.println("Peak Element: " + peak);
    }
}
