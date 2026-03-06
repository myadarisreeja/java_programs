package medium_sps;

import java.util.Scanner;

public class LongestSmallestPalindrome {
	public static boolean isPalindrome(String str) {
		String rev="";
		for(int i=str.length()-1;i>=0;i--) {
			rev+=str.charAt(i);
		}
		return str.equalsIgnoreCase(rev);
	}
	public static void findLongestSmallest(String str) {
		String[] words = str.split(" ");
        String longest = "";
        String smallest = null;

        for (int i = 0; i < words.length; i++) {
            if (isPalindrome(words[i])) {
                if (words[i].length() > longest.length()) {
                    longest = words[i];
                }
                
                if (smallest == null || words[i].length() < smallest.length()) {
                    smallest = words[i];
                }
            }
        }

        if (smallest != null) {
            System.out.println("Smallest palindrome word: " + smallest);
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
        findLongestSmallest(str);
	}
}
