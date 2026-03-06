package adavance_pattern;

import java.util.Scanner;

public class HollowNumberPyramid {
	public static void hollow(int rows,int col) {
		int num=1;
		int space=rows-1;
		int star=1;
		for(int i=1;i<=rows;i++) {
			for(int j=1;j<=space;j++) {
				System.out.print(" "+" ");
			}
			for(int j=1;j<=star;j++) {
				if(j==1 || j==star || i==rows) {
					System.out.print(num+" ");
				}
				else {
					System.out.print(" "+" ");
				}
			}
			System.out.println();
			space--;
			star=star+2;
			num++;
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter rows");
		int rows=sc.nextInt();
		System.out.println("enter columns");
		int col=sc.nextInt();
		hollow(rows,col);
	}

}

/*      1 
      2   2 
    3       3 
  4           4 
5 5 5 5 5 5 5 5 5 */
