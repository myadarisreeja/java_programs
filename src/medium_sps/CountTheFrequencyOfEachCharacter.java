package medium_sps;

import java.util.Scanner;

public class CountTheFrequencyOfEachCharacter {
	public static void frequency(String str) {
		char[] ch=str.toCharArray();
		int count=0;
		for(int i=0;i<ch.length;i++) {
		    count++;	
		}
		System.out.println(count+"is the frequency of string ");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        System.out.println("Enter string:");
        String str = sc.nextLine();
        frequency(str);
	}

}
