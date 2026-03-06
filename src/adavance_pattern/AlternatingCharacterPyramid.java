package adavance_pattern;

import java.util.Scanner;

public class AlternatingCharacterPyramid {
	public static void alternate(int rows,int col) {
		for(int i=1;i<=rows;i++) {
			for(int j=i;j<=col;j++) {
				System.out.print(" "+" ");
			}
			
			for(int j=i;j>=1;j--) {
				if(j%2!=0) {
					System.out.print("1"+" ");
				}
				else {
					System.out.print("A"+" ");
				}
			}
			for(int j=2;j<=i;j++) {
				if(j%2!=0) {
					System.out.print("1"+" ");
				}
				else {
					System.out.print("A"+" ");
				}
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
		alternate(rows,col);
	}

}

/*        1 
        A 1 A 
      1 A 1 A 1 
    A 1 A 1 A 1 A 
  1 A 1 A 1 A 1 A 1 */
