package adavance_pattern;

import java.util.Scanner;

public class PascalNumberPattern {
	public static void pascal(int rows) {
	
		for(int i=0;i< rows;i++) {
			
			for(int j=0;j<rows-i;j++) {
				System.out.print(""+" ");
			}
			int n=1;
			for(int k=0;k<=i;k++) {
				System.out.print(n+" ");
				n=n*(i-k)/(k+1);
			}
			System.out.println();
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int rows=sc.nextInt();
		pascal(rows);
	}

}
