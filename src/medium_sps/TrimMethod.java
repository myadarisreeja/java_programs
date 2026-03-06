package medium_sps;

import java.util.Scanner;

public class TrimMethod {
	public static void trim(String str) {
		int i=0,j=str.length()-1;
		while(i<=j && str.charAt(i)==' ') {
			i++;
		}
		while(i>=j && str.charAt(j)==' ') {
			j--;
		}
		String output=str.substring(i, j);
		System.out.println(output);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        System.out.println("Enter string:");
        String str = sc.nextLine();
        trim(str);
	}

}
