package chapter2patterns;

import java.util.Scanner;

public class SumofIndicesPattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in); 
		System.out.println("enter n value");
		int n=sc.nextInt();
		for(int i=0;i<n;i++) {
			for(int j=i;j<i+4;j++) {
				System.out.print(j+" ");
			}
			System.out.println();
		}
	}

}

/*enter n value
4
0 1 2 3 
1 2 3 4 
2 3 4 5 
3 4 5 6 
*/