package string_advance;

import java.util.Scanner;

public class ReverseAllButSpecialSamePlace {
	public static String reverse(String s) {
        char[] arr = s.toCharArray();
        int left = 0, right = arr.length - 1;

        while (left < right) {

            if (!isLetter(arr[left])) {
                left++;
            }
            else if (!isLetter(arr[right])) {
                right--;
            }
            else {
                char t = arr[left];
                arr[left] = arr[right];
                arr[right] = t;
                left++;
                right--;
            }
        }

        return new String(arr);
    }

    static boolean isLetter(char c) {
        return (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z');
    }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter  string1: ");
        String str1 = sc.nextLine();
        System.out.println(reverse(str1));
	}

}
