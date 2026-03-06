package string_advance;

import java.util.Scanner;

public class ImplementStr {
	public static int strstr(String str1, String str2) {
        int n = str1.length();
        int m = str2.length();
        for (int i = 0; i <= n - m; i++) {
           int j;
            for ( j = 0; j < m; j++) {
                if (str1.charAt(i + j) != str2.charAt(j)) {
                    break;
                }
            }
            if (j == m) {
                return i;
            }
        }

        return -1; // not found
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter main string: ");
        String text = sc.nextLine();
        System.out.print("Enter pattern: ");
        String pattern = sc.nextLine();
        int result = strstr(text, pattern);
        System.out.println("Output: " + result);
    }
}

/*2. Implement strstr() Function 
Implement your own version of the strstr() function to find the first occurrence of a substring. 

Find where the pattern (small string) first appears inside the main string.
If found → return starting index
 If not found → return -1 
 
Example: 
Input: "hello", "ll" 
Output: 2

Enter main string: sree
Enter pattern: sr
Output: 0*/