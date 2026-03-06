package string_advance;

import java.util.Scanner;

public class RunLengthEncoding {
	public static String encode(String s) {
        String result = "";
        int count = 1;

        for (int i = 0; i < s.length(); i++) {

            if (i < s.length() - 1 && s.charAt(i) == s.charAt(i + 1)) {
                count++;
            } 
            else {
                result = result + s.charAt(i) + count;
                count = 1;  
            }
        }

        return result;
    }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter  string: ");
        String str = sc.nextLine();
        System.out.println(encode(str));
	}

}
/*5. Run-Length Encoding 
Compress a string using run-length encoding. 
 
Example: 
Input: "aaabbc" 
Output: "a3b2c1" 

Enter  string: aabb
a2b2*/