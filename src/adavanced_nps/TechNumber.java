package adavanced_nps;

import java.util.Scanner;

public class TechNumber {
	
	public static void isTech(int n) {
		int temp=n;
		int count = 0;
        while (temp != 0) {
            temp = temp / 10;
            count++;
        }
        if(count%2!=0) {
        	System.out.println("not tech number");
        	return;
        }
        
        int halfdigits=count/2;
        int divisor=1;
        for(int i=0;i<halfdigits;i++) {
        	divisor=divisor*10;
        }
        int firstHalf=n/divisor;
        int secondHalf=n%divisor;
        int sum=firstHalf+secondHalf;
        int square=sum*sum;
        if(square==n) {
        	System.out.println("tech number");
        }
        else {
        	System.out.println("not tech number");
        }
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter n value");
		int n=sc.nextInt();
		isTech(n);
	}

}
