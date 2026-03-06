package day3_string_programs;

import java.util.Scanner;

public class Digits {
	public static void digits(String str) {
		String output="";
		for(int i=0;i<str.length();i++) {
			char ch=str.charAt(i);
			if(ch>='0'&& ch<='9') {
				output=output+ch;
			}
		}
		System.out.println(output);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String str=sc.next();
		digits(str);
	}

}
