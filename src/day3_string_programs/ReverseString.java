package day3_string_programs;

import java.util.Scanner;

public class ReverseString {
	public static void reverse(String str) {
		String rev="";
		for(int i=str.length()-1;i>=0;i--) {
			rev=rev+str.charAt(i);
		}
		System.out.print(rev);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String str=sc.next();
		reverse(str);
	}

}
