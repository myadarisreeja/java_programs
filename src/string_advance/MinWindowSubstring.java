package string_advance;

import java.util.Scanner;

public class MinWindowSubstring {
	public static String minWindow(String s, String t) {

	    String best = "";
	    int bestLen = Integer.MAX_VALUE;

	    for (int i = 0; i < s.length(); i++) {

	        for (int j = i + 1; j <= s.length(); j++) {

	            String window = s.substring(i, j);

	            // built-in check using String.contains()
	            if (containsAllChars(window, t)) {

	                if (window.length() < bestLen) {
	                    bestLen = window.length();
	                    best = window;
	                }
	                break;
	            }
	        }
	    }
	    return best;
	}

	public static boolean containsAllChars(String window, String t) {

	    for (int i = 0; i < t.length(); i++) {
	        String ch = String.valueOf(t.charAt(i));

	        if (!window.contains(ch)) {
	            return false;
	        }
	    }
	    return true;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter  string1: ");
        String str1 = sc.nextLine();
        System.out.print("Enter  string2: ");
        String str2 = sc.nextLine();
        System.out.println(minWindow(str1,str2));
	}

}
