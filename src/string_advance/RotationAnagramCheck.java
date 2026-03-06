package string_advance;

import java.util.Arrays;

public class RotationAnagramCheck {
	public static boolean isAnagram(String s1, String s2) {
        if (s1.length() != s2.length()) return false;

        s1=s1.toLowerCase();
        s2=s2.toLowerCase();
        char ch1[]=s1.toCharArray();
        char ch2[]=s2.toCharArray();
        Arrays.sort(ch1);
        Arrays.sort(ch2);
        for(int i=0;i<ch1.length;i++) {
        	if(ch1[i]!=ch2[i]) return false;
        }
        return true;
    }

    // check rotation using s1+s1 trick
    public static boolean isRotation(String s1, String s2) {
        if (s1.length() != s2.length()) return false;
        String combined = s1 + s1;
        return combined.contains(s2);   // built-in allowed
    }

    public static boolean check(String s1, String s2) {
        return isRotation(s1, s2) && isAnagram(s1, s2);
    }

    public static void main(String[] args) {
        System.out.println(check("abcde", "cdeab"));
    }
}
