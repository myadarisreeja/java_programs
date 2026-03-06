package string_advance;

import java.util.Scanner;

public class CaptialFirst {
	public static String capitalize(String s) {
        String result = ""; 
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (i == 0 || s.charAt(i - 1) == ' ') {
                if (c >= 'a' && c <= 'z') {
                    c = (char)(c - 32);  
                }
            }
            result = result + c;
        }
        return result;
    }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter  string: ");
        String str = sc.nextLine();
        System.out.println(capitalize(str));
	}

}

/*Enter  string: mahendra sreeja
Mahendra Sreeja
*/