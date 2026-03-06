package adavance_pattern;

import java.util.Scanner;

public class AlphabetHourglass {
	public static void alphabet(int n) {
		
		for(int i=n;i>=1;i--) {
			for(int j=i;j<n;j++) {
				System.out.print(" "+" ");
			}
			char ch = (char)('A' + i - 1);
			for(int j=i;j>=1;j--) {
				System.out.print(ch+" ");
				ch--;
			}
			ch+=2;
			for(int j=2;j<=i;j++) {
				System.out.print(ch+" ");
				ch++;
			}
			
			System.out.println();
			
		}
		
		//lower
		for(int i=2;i<=n;i++) {
			for(int j=i;j<n;j++) {
				System.out.print(" "+" ");
			}
			char ch = (char)('A' + i - 1);
			for(int j=i;j>=1;j--) {
				System.out.print(ch+" ");
				ch--;
			}
			ch+=2;
			for(int j=2;j<=i;j++) {
				System.out.print(ch+" ");
				ch++;
			}
			
			System.out.println();
			
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter rows");
		int n=sc.nextInt();
		alphabet(n);
	}

}
/*
E D C B A B C D E 
  D C B A B C D 
    C B A B C 
      B A B 
        A 
      B A B 
    C B A B C 
  D C B A B C D 
E D C B A B C D E */

