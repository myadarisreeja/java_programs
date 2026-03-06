package miscellaneous_numberseries;

import java.util.Scanner;

public class GCFThreeNumbers {
	public static void gcf(int n1,int n2,int n3) {
		int hcf=1;
		for(int i=1;i<=n1&&i<=n2&&i<=n3;i++) {
			if(n1%i==0 && n2%i==0 && n3%i==0) {
				hcf=i;
			}
		}
		System.out.println("hcf of 3 numbers: "+hcf);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter n value");
		int n1=sc.nextInt();
		int n2=sc.nextInt();
		int n3=sc.nextInt();
		gcf(n1,n2,n3);
	}

}
