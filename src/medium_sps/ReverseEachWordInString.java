package medium_sps;

import java.util.Scanner;

public class ReverseEachWordInString {
	public static void wordReverse(String str) {
		String[] words = str.split(" ");
		for(int i=words.length-1;i>=0;i--) {
			System.out.print(words[i]+" ");
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        System.out.println("Enter string:");
        String str = sc.nextLine();
        wordReverse(str);
	}

}
