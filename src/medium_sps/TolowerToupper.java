package medium_sps;

import java.util.Scanner;

public class TolowerToupper {
	public static String lower(String str) {
		String lower="";
		for(int i=0;i<str.length();i++){
			char ch=str.charAt(i);
			if(ch>='A' && ch<='Z') {
				lower=lower+(char)(ch+32);
			}
			else {
				lower=lower+ch;
			}
		}
		return lower;
	}
	public static String upper(String str) {
		String upper="";
		for(int i=0;i<str.length();i++) {
			char ch=str.charAt(i);
			if(ch>='a' && ch<='z') {
				upper=upper+(char)(ch-32);
			}
			else {
				upper=upper+ch;
			}
		}
		return upper;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        System.out.println("Enter string:");
        String str = sc.nextLine();
        System.out.println(lower(str));
        System.out.println(upper(str));
	}

}
