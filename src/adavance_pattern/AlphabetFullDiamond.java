package adavance_pattern;

import java.util.Scanner;

public class AlphabetFullDiamond {
	public static void alphabetDiamond(int n) {
		for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" "+" ");//space creation
            }
            char ch = 'A';
            for (int j = 1; j <= i; j++) {
                System.out.print(ch+" ");
                ch++;
            }
            ch--;
            for (int j = 1; j < i; j++) {
                ch--;
                System.out.print(ch+" ");
            }
            System.out.println();
        }

        // LOWER HALF
        for (int i = n - 1; i >= 1; i--) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" "+" ");
            }
            char ch = 'A';
            for (int j = 1; j <= i; j++) {
                System.out.print(ch+" ");
                ch++;
            }
            ch--;
            for (int j = 1; j < i; j++) {
                ch--;
                System.out.print(ch+" ");
            }
            System.out.println();
        }
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter rows");
		int n=sc.nextInt();
		alphabetDiamond(n);
	}

}
/*      A 
      A B A 
    A B C B A 
  A B C D C B A 
A B C D E D C B A 
  A B C D C B A 
    A B C B A 
      A B A 
        A 
*/