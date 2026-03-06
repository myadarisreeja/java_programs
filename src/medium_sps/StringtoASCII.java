package medium_sps;

import java.util.Scanner;

public class StringtoASCII {
	public static void ascii(String str) {
		for(int i=0;i<str.length();i++) {
			char ch=str.charAt(i);
			int asci=(int) ch;
			System.out.println(ch + " -> " + asci);
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        System.out.println("Enter string:");
        String str = sc.nextLine();
        ascii(str);
	}

}
