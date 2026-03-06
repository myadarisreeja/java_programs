package adavance_pattern;

import java.util.Scanner;

public class HollowDiamondwithAlphabets {
	 public static void alphabetDiamond(int n) {

	        // UPPER HALF
	        for (int i = 1; i <= n; i++) {
	            printRow(i, n);
	        }

	        // LOWER HALF
	        for (int i = n - 1; i >= 1; i--) {
	            printRow(i, n);
	        }
	    }

	    public static void printRow(int i, int n) {

	        // leading spaces
	        for (int s = 1; s <= (n - i) * 2; s++) {
	            System.out.print(" ");
	        }

	        char ch = (char) ('A'+ i - 1);

	        if (i == 1) {                         // only one letter in first & last row
	            System.out.print(ch);
	        } else {
	            System.out.print(ch+" ");             // first letter

	            for (int s = 1; s <= (i - 1) * 4 - 3; s++) {
	                System.out.print(" ");        // hollow space
	            }

	            System.out.print(ch+" ");             // second letter
	        }

	        System.out.println();
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        System.out.println("enter rows");
	        int n = sc.nextInt();
	        alphabetDiamond(n);
	    
	    }
}
