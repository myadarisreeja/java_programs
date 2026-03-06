package day3_string_programs;

import java.util.Scanner;

public class ExtractCharacters {
	public static void characters(String str) {
		for(int i=0;i<str.length();i++) {
			char ch=str.charAt(i);
			System.out.println(i+"-->"+ch);
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String str=sc.nextLine();
		characters(str);
	}

}
