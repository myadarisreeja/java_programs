package medium_sps;

import java.util.Scanner;

public class ReverseStringMaintainingSpace {
    public static String reverseSpaces(String str) {
        char[] ch = str.toCharArray();
        char[] result = new char[ch.length];
        for (int i = 0; i < ch.length; i++) {
            if (ch[i] == ' ') {
                result[i] = ' ';
            }
        }
        
        int j = ch.length - 1;
        for (int i = 0; i < ch.length; i++) {
            if (ch[i] != ' ') {
                while (j >= 0 && result[j] == ' ') {
                    j--;
                }
                if (j >= 0) {
                    result[j] = ch[i];
                    j--;
                }
            }
        }

        return new String(result);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter string:");
        String str = sc.nextLine(); 
        String out = reverseSpaces(str);
        System.out.println("Output: " + out);
        
    }
}