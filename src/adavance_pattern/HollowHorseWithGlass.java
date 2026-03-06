package adavance_pattern;

import java.util.Scanner;

public class HollowHorseWithGlass {
	static void printFullRow(int n) {
        for (int i = 0; i < n; i++)
            System.out.print((char)('A' + i) + " ");
        for (int i = n - 2; i >= 0; i--)
            System.out.print((char)('A' + i) + " ");
    }

    static void printHollowRow(int i, int n) {
        for (int s = 1; s < i; s++)
            System.out.print("  ");   // leading spaces

        char ch = (char)('A' + i - 1);
        System.out.print(ch + " ");   // left alphabet

        for (int s = 1; s <= (n - i) * 2 - 1; s++)
            System.out.print("  ");   // inside hollow

        System.out.print(ch);         // right alphabet
    }

    public static void alphabet(int n) {

        // TOP
        printFullRow(n);    
        System.out.println();

        // Upper hollow part
        for (int i = 2; i < n; i++) {
            printHollowRow(i, n);
            System.out.println();
        }

        // Middle single character
        for (int s = 1; s < n; s++)
            System.out.print("  ");
        System.out.println((char)('A' + n - 1));   

        // Lower hollow part
        for (int i = n - 1; i >= 2; i--) {
            printHollowRow(i, n);
            System.out.println();
        }

        // BOTTOM
        printFullRow(n);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter rows: ");
        alphabet(sc.nextInt());
    }
}
/*
A B C D E D C B A 
  B           B
    C       C
      D   D
        E
      D   D
    C       C
  B           B
A B C D E D C B A */