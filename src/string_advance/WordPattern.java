package string_advance;

import java.util.Scanner;

public class WordPattern {
	public static boolean wordPattern(String pattern, String str) {
	    int n = pattern.length();
	    String[] words = new String[n];
	    int wIndex = 0;
	    // manually extract words but short
	    String word = "";
	    for (int i = 0; i < str.length(); i++) {
	        if (str.charAt(i) == ' ') {
	            words[wIndex++] = word;
	            word = "";
	        } else {
	            word += str.charAt(i);
	        }
	    }
	    words[wIndex] = word;

	    if (wIndex + 1 != n) return false;

	    // pattern check
	    for (int i = 0; i < n; i++) {
	        char c1 = pattern.charAt(i);
	        String w1 = words[i];

	        for (int j = i + 1; j < n; j++) {
	            char c2 = pattern.charAt(j);
	            String w2 = words[j];

	            if (c1 == c2 && !w1.equals(w2)) return false;
	            if (c1 != c2 && w1.equals(w2)) return false;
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
        System.out.println(wordPattern(str1,str2));
	}
}
