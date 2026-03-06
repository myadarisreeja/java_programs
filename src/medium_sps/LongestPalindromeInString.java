package medium_sps;

import java.util.Scanner;

public class LongestPalindromeInString {
	public static boolean isPalindrome(String str) {
		String rev="";
		for(int i=str.length()-1;i>=0;i--) {
			rev+=str.charAt(i);
		}
		return str.equalsIgnoreCase(rev);
	}
	public static void longest(String str) {
		String[] words = str.split(" ");
        String longest = "";
        for (int i = 0; i < words.length; i++) {
            if (isPalindrome(words[i]) && words[i].length() > longest.length()) {
                longest = words[i];
            }
        }
        if (longest!=null) {
            System.out.println("Longest palindrome word: " + longest);
        } else {
            System.out.println("No palindrome word found.");
        }
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        System.out.println("Enter string:");
        String str = sc.nextLine();
        longest(str);
	}

}
