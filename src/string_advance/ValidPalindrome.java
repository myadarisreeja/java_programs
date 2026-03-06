package string_advance;

import java.util.Scanner;

public class ValidPalindrome {
	public static boolean isPalindrome(String s) {
        String clean = "";
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if ((c >= 'a' && c <= 'z') ||
                (c >= 'A' && c <= 'Z') ||
                (c >= '0' && c <= '9')) {
                if (c >= 'A' && c <= 'Z') {
                    c = (char)(c + 32);
                }

                clean = clean + c;
            }
        }
        for (int i = 0, j = clean.length() - 1; i < j; i++, j--) {
            if (clean.charAt(i) != clean.charAt(j)) {
                return false;
            }
        }

        return true;
    }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter  string: ");
        String str = sc.nextLine();
        System.out.println(isPalindrome(str));
	}

}
