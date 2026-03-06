package string_advance;

import java.util.Scanner;

public class AllSubStrings {
	public static void subString(String s) {
		for (int start = 0; start < s.length(); start++) {

            String temp = "";

            for (int end = start; end < s.length(); end++) {
                temp = temp + s.charAt(end);
                System.out.println(temp);
            }
        }
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter  string: ");
        String str = sc.nextLine();
        subString(str);
	}

}
