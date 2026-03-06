package day4_medium_nps;

import java.util.Scanner;

public class NthSmallest {
	public static int NthSmallest(int num,int n) {
		int NthSmallest=-1;
		int prevSmallest=-1;
		for(int i=1;i<=n;i++) {
			int currentSmallest=10;
					int temp=n;
			while(temp!=0) {
				int digit=temp%10;
				if(digit>prevSmallest && digit<currentSmallest) 
					currentSmallest=digit;
					temp=temp/10;
			}
				if(currentSmallest==10) {
					System.out.println("not a distinct digit");
					return -1;
				}
				NthSmallest=currentSmallest;
				prevSmallest=currentSmallest;
			}
			return NthSmallest;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        System.out.print("Enter n value: ");
        int n = sc.nextInt();
        int result = NthSmallest(num, n);
        System.out.println("smallest: "+result);
	        
	    }

}
