package day3_string_programs;

import java.util.Scanner;

public class SpecialCharacters {
	public static void special(String str) {
		String output="";
		for(int i=0;i<str.length();i++) {
			char ch=str.charAt(i);
			if(!((ch>='A'&&ch<='Z' || ch>='a'&&ch<='z')||(ch>='0'&&ch<='9'))) {
				System.out.println(ch);
			}
		}
			
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String str=sc.next();
		special(str);
	}

}
