package medium_sps;

import java.util.Scanner;

public class ReplaceVowelsWithChar {
	public static void replaceVowels(String str) {
		String output="";
		for(int i=0;i<str.length();i++) {
			char ch=str.charAt(i);
			if(ch =='a' ||ch=='e' |ch=='i' || ch=='o' || ch=='u' || ch=='A' || ch=='E' || ch=='I' ||ch=='O' ||ch=='U'){
				output=output+"%";
			}
			else {
				output=output+ch;
			}
		}
		System.out.println(output);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        System.out.println("Enter string:");
        String str = sc.nextLine();
        replaceVowels(str);
	}

}
