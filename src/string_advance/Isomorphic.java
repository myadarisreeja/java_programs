package string_advance;

import java.util.Scanner;

public class Isomorphic {
	public static boolean isIsomorphic(String s1, String s2) {

        if (s1.length() != s2.length())
            return false;
        for (int i = 0; i < s1.length(); i++) {
            char c1 = s1.charAt(i);
            char c2 = s2.charAt(i);

            for (int j = 0; j < i; j++) {
                if (s1.charAt(j) == c1) {
                    if (s2.charAt(j) != c2) {
                        return false;
                    }
                }
            }
        }

        for (int i = 0; i < s2.length(); i++) {
            char c1 = s2.charAt(i);
            char c2 = s1.charAt(i);

            for (int j = 0; j < i; j++) {
                if (s2.charAt(j) == c1) {
                    if (s1.charAt(j) != c2) {
                        return false;
                    }
                }
            }
        }

        return true;
    }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter main string: ");
        String str1 = sc.nextLine();
        System.out.print("Enter  string: ");
        String str2 = sc.nextLine();
        System.out.println(isIsomorphic(str1,str2));
	}

}
/*👉 Every character in the first string can be replaced with a unique character in the second string,
👉 AND the pattern of mapping is consistent everywhere.

Important rules:

One character can map to only one character. (e → a only)

Two different characters cannot map to the same character. (g → d, g → d is okay, but g → d and g → a is not)

The pattern must match.
Enter main string: egg
Enter  string: add
true*/