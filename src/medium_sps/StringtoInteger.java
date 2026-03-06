package medium_sps;

import java.util.Scanner;

public class StringtoInteger {
	public static void integer(String str) {
		int num=0;
		for(int i=0;i<str.length();i++) {
			char ch=str.charAt(i);
			int digit=ch-'0';
			num=num*10+digit;
		}
		System.out.println(num);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        System.out.println("Enter string:");
        String str = sc.nextLine();
        integer(str);
	}

}
