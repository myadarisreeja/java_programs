package medium_sps;

import java.util.Scanner;

public class SmallestPalindromeInString {
	public static boolean isPalindrome(String str) {
		String rev="";
		for(int i=str.length()-1;i>=0;i--) {
			rev+=str.charAt(i);
		}
		return str.equalsIgnoreCase(rev);
	}
	public static void smallest(String str) {
		String[] words = str.split(" ");
		 String smallest = null;
        for (int i = 0; i < words.length; i++) {
        	if (isPalindrome(words[i])) {
                if (smallest == null || words[i].length() < smallest.length()) {
                    smallest = words[i];
                }
            }
        }
        if (smallest!=null) {
            System.out.println("smallest palindrome word: " + smallest);
        } else {
            System.out.println("No palindrome word found.");
        }
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        System.out.println("Enter string:");
        String str = sc.nextLine();
        smallest(str);
	}

}
