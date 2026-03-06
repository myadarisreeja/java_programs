package day3_string_programs;

import java.util.Scanner;

public class Alphabets {
	public static void alphabets(String str) {
		for(int i=0;i<str.length();i++) {
			char ch=str.charAt(i);
			if(ch>='A'&&ch<='Z' || ch>='a'&&ch<='z') {
				System.out.println(ch);
			}
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String str=sc.nextLine();
		alphabets(str);
	}

}
