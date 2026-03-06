package adavance_pattern;

import java.util.Scanner;

public class Zig_ZagAlphabetPyramid {
	public static void zigzag(int rows,int col) {
		char k = 'A';
        for (int i = 1; i <= rows; i++) {
            for (int j = rows; j > i; j--) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print(k + " ");
                k++;      
            }
            System.out.println();  
        }
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter rows");
		int rows=sc.nextInt();
		System.out.println("enter columns");
		int col=sc.nextInt();
		zigzag(rows,col);
	}

}
