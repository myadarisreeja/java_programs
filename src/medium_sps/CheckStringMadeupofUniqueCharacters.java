package medium_sps;

import java.util.Scanner;

public class CheckStringMadeupofUniqueCharacters {
	public static void uniqueString(String str) {
		char[] ch=str.toCharArray();
		String res="";
		 boolean hasDuplicate = false;
		for(int i=0;i<ch.length;i++) {
			for(int j=i+1;j<ch.length;j++) {
				if (ch[i] == ch[j]) { 
					hasDuplicate = true;
                    res+=ch[j];
				}
			}	
		}
		if (hasDuplicate) {
            System.out.println("Duplicate characters: " + res);
            System.out.println("The string is NOT made up of unique characters.");
        } else {
            System.out.println("The string IS made up of unique characters.");
        }
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        System.out.println("Enter string:");
        String str = sc.nextLine();
        uniqueString(str);
	}
}
