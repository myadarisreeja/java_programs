package medium_sps;

import java.util.Scanner;

public class ReplaceAllSpaceInString {
	public static void replaceSpaces(String str) {
		String result="";
		for(int i=0;i<str.length();i++) {
			if(str.charAt(i)==' ') {
				result +="%20";
			}
			else
				result+=str.charAt(i);
		}
		System.out.println(result);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        System.out.println("Enter string:");
        String str = sc.nextLine();
        replaceSpaces(str);
	}

}
//16. Replace all spaces in a string with '%20'. 
/*Enter string:
java is a
java%20is%20a
*/