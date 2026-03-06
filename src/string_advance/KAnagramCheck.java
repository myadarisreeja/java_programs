package string_advance;

import java.util.Arrays;

public class KAnagramCheck {
	public static boolean isKAnagram(String s1, String s2, int k) {
		 if (s1.length() != s2.length()) return false;
		    char[] a = s1.toCharArray();
		    char[] b = s2.toCharArray();
		    Arrays.sort(a);
		    Arrays.sort(b);
		    int changes = 0;
		    for (int i = 0; i < a.length; i++) {
		        if (a[i] != b[i]) {
		            changes++;
		        }
		    }
		    return changes / 2 <= k;  
    }

    public static void main(String[] args) {
        System.out.println(isKAnagram("anagram", "grammar", 4));
    }
}
/*s1: "hello"
s2: "bello"
k = 1

Only one change is needed → h → b
✔ So YES, they are k-anagrams.

Output: true*/