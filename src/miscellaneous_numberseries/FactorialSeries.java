package miscellaneous_numberseries;

import java.util.Scanner;

public class FactorialSeries {
	public static void factSeries(int n) {
		int fact=1;
		for(int i=1;i<=n;i++) {
			fact*=i;
			System.out.print(fact+" ");
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter n value");
		int n=sc.nextInt();
		factSeries(n);
	}

}
