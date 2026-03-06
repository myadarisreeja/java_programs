package medium_sps;

import java.util.Scanner;

public class CheckTwoStringRotation {
	public static void checkRotation(String str1,String str2) {
		if(str1.length()!=str2.length()) {
			System.out.println("given 2 string are with different length");
		}
		
		String combined=str1+str1;
		if(combined.contains(str2)) {
			System.out.println("Yes, the strings are rotations of each other.");
		}
		else System.out.println("No, the strings are rotations of each other.");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        System.out.println("Enter string:");
        String str1 = sc.nextLine();
        System.out.println("Enter string:");
        String str2 = sc.nextLine();
        checkRotation(str1,str2);
	}

}

//Check if two strings are rotations of each other. 
