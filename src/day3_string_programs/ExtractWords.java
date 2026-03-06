package day3_string_programs;

import java.util.Scanner;

public class ExtractWords {
	public static void words(String str) {
		String word="";
		for(int i=0;i<str.length();i++) {
			char ch=str.charAt(i);
			if(ch!=' '){
				word=word+ch;
			}
			else {
				System.out.println(word);
				word="";
			}
		}
		System.out.println(word);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String str=sc.nextLine();
		words(str);
	}

}
