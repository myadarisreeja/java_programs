package adavance_pattern;

import java.util.Scanner;

public class NumberHourglass {
	public static void numberGlass(int n) {
		for(int i=5;i>=1;i--) {
			for(int j=i;j<n;j++) {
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
		for(int i=2;i<=n;i++) {
			for(int j=i;j<n;j++) {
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
		int n=sc.nextInt();
		numberGlass(n);
	}

}

/*
 *5 4 3 2 1 2 3 4 5 
    4 3 2 1 2 3 4 
      3 2 1 2 3 
        2 1 2 
          1 
        2 1 2 
      3 2 1 2 3 
    4 3 2 1 2 3 4 
  5 4 3 2 1 2 3 4 5 */

