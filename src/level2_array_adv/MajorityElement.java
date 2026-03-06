package level2_array_adv;

import java.util.Scanner;

public class MajorityElement {
	public static int findMajority(int[] arr) {
        int element = 0;
        int count = 0;

        for (int i = 0; i < arr.length; i++) {
            if (count == 0) {
                element = arr[i];
                count = 1;
            } else if (arr[i] == element) {
                count++;
            } else {
                count--;
            }
        }

        return element; 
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
        int result = findMajority(arr);
        System.out.println("Majority Element: " + result);
    }
}


/*Input:
[2, 2, 1, 1, 1, 2, 2]

Output:
2

Reason:
2 appears 4 times, 1 appears 3 times → majority is 2*/