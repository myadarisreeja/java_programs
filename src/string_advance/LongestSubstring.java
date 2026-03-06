package string_advance;

import java.util.Scanner;

public class LongestSubstring {
	public static int longest(String s) {
	    int max = 0;
	    for (int i = 0; i < s.length(); i++) {
	        for (int j = i; j < s.length(); j++) {
	            // check if s[j] is repeated in current window [i..j]
	            boolean repeated = false;
	            for (int k = i; k < j; k++) {
	                if (s.charAt(k) == s.charAt(j)) {
	                    repeated = true;
	                    break;
	                }
	            }

	            if (repeated) break;

	            int len = j - i + 1;
	            if (len > max) max = len;
	        }
	    }
	    return max;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter  string1: ");
        String str1 = sc.nextLine();
        System.out.println(longest(str1));
	}

}
