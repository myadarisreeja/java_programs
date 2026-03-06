package string_advance;

import java.util.Scanner;

public class DecodeString {
	public static String decode(String s) {
        int n = 0;
        String res = "";
        String[] strStack = new String[100];
        int[] numStack = new int[100];
        int top = -1;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ch >= '0' && ch <= '9') {
                n = n * 10 + (ch - '0');
            }
            else if (ch == '[') {
                strStack[++top] = res; 
                numStack[top] = n;
                res = "";
                n = 0;
            }
            else if (ch == ']') {
                String temp = "";
                int count = numStack[top];
                while (count-- > 0) temp += res;
                res = strStack[top] + temp;
                top--;
            }
            else {
                res += ch;  
            }
        }

        return res;
    }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter  string1: ");
        String str1 = sc.nextLine();
        System.out.println(decode(str1));
	}

}
