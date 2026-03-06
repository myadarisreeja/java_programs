package string_advance;

import java.util.Scanner;

public class RemoveChars {
	public static String removeChars(String str1, String str2) {
		 String result = ""; 
		    for (int i = 0; i < str1.length(); i++) {
		        char c = str1.charAt(i);
		        boolean found = false;
		        for (int j = 0; j < str2.length(); j++) {
		            if (c == str2.charAt(j)) {
		                found = true;
		                break;
		            }
		        }

		        if (!found) {
		            result = result + c; 
		        }
		    }

		    return result;
    }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
        System.out.print("Enter main string: ");
        String str1 = sc.nextLine();
        System.out.print("Enter  string: ");
        String str2 = sc.nextLine();
        System.out.println(removeChars(str1,str2));
	}

}
/*Enter main string: water
Enter  string: wat
er*/