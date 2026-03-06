package medium_sps;

import java.util.Scanner;

public class FirstRepeatingCharacter {
	public static void firstReapting(String str) {
		char[] ch=str.toCharArray();
		boolean found=false;
		for(int i=0;i<ch.length;i++) {
			for(int j=i+1;j<ch.length;j++) {
				if(ch[i]==ch[j]) {
					System.out.println("first repeated character: "+ch[i]);
					found=true;
					break;
				}
			}
			if(found) 
				break;
		}
		if(!found) {
			System.out.println("there no characters");
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        System.out.println("Enter string:");
        String str = sc.nextLine();
        firstReapting(str);
	}

}
