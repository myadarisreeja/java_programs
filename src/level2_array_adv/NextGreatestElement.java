package level2_array_adv;

import java.util.Arrays;
import java.util.Scanner;

public class NextGreatestElement {
	public static void replaceWithNextGreatest(int[] arr) {
	    int max = -1;
	    for (int i = arr.length - 1; i >= 0; i--) {
	        int temp = arr[i]; 
	        if (temp > max) {  
	            max = temp;
	        }
	        arr[i] = max; 
	    }
	    arr[arr.length-1]=-1;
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
        replaceWithNextGreatest(arr);
        System.out.println("Output: " + Arrays.toString(arr));
    }
}
/*Enter size: 5
Enter elements:
2 5 4 3 1
Output: [5, 4, 3, 1, -1]*/
