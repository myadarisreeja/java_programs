package adavance_pattern;

import java.util.Scanner;

public class NumberMirrorPyramid {
	public  static void pyramid(int rows,int col) {
	for(int i=1;i<=rows;i++) {
		for(int j=i;j<col;j++) {
			System.out.print(" "+" ");
		}
		for(int j=i;j>=1;j--) {
			System.out.print(j+" ");
		}
		for(int j=2;j<=i;j++) {
			System.out.print(j+" ");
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
		pyramid(rows,col);
	}

}
/*      1   
      2 1 2 
    3 2 1 2 3 
  4 3 2 1 2 3 4 
5 4 3 2 1 2 3 4 5 */