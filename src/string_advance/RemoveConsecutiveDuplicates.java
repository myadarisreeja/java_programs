package string_advance;

import java.util.Scanner;

public class RemoveConsecutiveDuplicates {
	public static String removeConsecutive(String str) {
        String result = "";
        result = result + str.charAt(0); 
        for (int i = 1; i < str.length(); i++) {
            if (str.charAt(i) != str.charAt(i - 1)) {
                result = result + str.charAt(i);
            }
        }
        return result;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter string: ");
        String input = sc.nextLine();
        String output = removeConsecutive(input);
        System.out.println("Output: " + output);
    }
}
/*Enter string: aabb
Output: ab*/