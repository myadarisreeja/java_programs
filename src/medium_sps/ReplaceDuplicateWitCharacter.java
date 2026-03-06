package medium_sps;

import java.util.Scanner;

public class ReplaceDuplicateWitCharacter {
	public static void ReplaceDuplicate(String str) {
		char[] ch=str.toCharArray();
	
		for(int i=0;i<ch.length;i++) {
			for(int j=i+1;j<ch.length;j++) {
				if (ch[i] == ch[j] && ch[i] != '*') { 
                    ch[j] = '*';
				}
			}
			System.out.print(ch[i]);	
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        System.out.println("Enter string:");
        String str = sc.nextLine();
        ReplaceDuplicate(str);
	}

}
