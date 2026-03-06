package medium_sps;

import java.util.Scanner;

public class SubStringMethod {
	public static void subString(String str1,String str2) {
		char[] ch=str1.toCharArray();
		String result="";
		boolean found=false;
		for(int i=0;i<ch.length;i++) {
			result+=ch[i];
			if(result.equals(str2)) {
				found=true;
				System.out.println(result+" sub string found");
			}
			if (result.length() > str2.length()) {
                result = "" + ch[i]; 
            }
		}
		if(!found) {
		System.out.println("Substring not found.");
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        System.out.println("Enter string:");
        String str1 = sc.nextLine();
        System.out.println("Enter string:");
        String str2 = sc.nextLine();
        subString(str1,str2);
	}

}
