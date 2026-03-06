package medium_sps;

import java.util.Scanner;

public class ReverseNumbersPresentInString {
	public static String findNumber(String str) {
		String num="";
		char[] ch=str.toCharArray();
		for(int i=0;i<ch.length;i++) {
			if(ch[i]>='0'  && ch[i]<='9') {
				num +=ch[i];
			}
		}
		return num;
	}
	public static String reverse(String num) {
			String rev="";
			for(int i=num.length()-1;i>=0;i--) {
				rev +=num.charAt(i);
			}
		return rev;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        System.out.println("Enter string:");
        String str = sc.nextLine();
        String numbers = findNumber(str);
        if (numbers.length() == 0) {
            System.out.println("No numbers present in the string.");
        } else {
            System.out.println("Numbers present: " + numbers);
            System.out.println("Reversed numbers: " + reverse(numbers));
        }
	}

}
