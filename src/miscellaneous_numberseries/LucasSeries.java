package miscellaneous_numberseries;

import java.util.Scanner;

public class LucasSeries {
	public static void lucas(int n) {
		int a=2;
		int b=1;
		if(n>1) System.out.print(a+" ");
		if(n>=1) System.out.print(b+" ");
		
		for(int i=3;i<=n;i++) {
			int sum=a+b;
			System.out.print(sum+" ");
		    a=b;
			b=sum;
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no.of terms..");
		int n=sc.nextInt();
		lucas(n);
	}

}
