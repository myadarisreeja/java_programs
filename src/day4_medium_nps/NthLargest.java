package day4_medium_nps;

import java.util.Scanner;

public class NthLargest {
	public static int nthLargestElement(int num, int n) {
       int nthLargest=0;
       int prevLargest=10;
       for(int i=1;i<=n;i++) {
    	   int currentLargest=0;int temp=num;
    	   while(temp!=0) {
    		   int digit=temp%10;
    		   if(digit<prevLargest && digit>currentLargest)
    			   currentLargest=digit;
    		   temp=temp/10;
    	   }
    	   if(currentLargest==0) {
    		   System.out.println("not a distinct digit");
    		   return -1;
    	   }
    	   nthLargest=currentLargest;
    	   prevLargest=currentLargest;
       }
       return nthLargest;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        System.out.print("Enter n value: ");
        int n = sc.nextInt();
        int result = nthLargestElement(num, n);
        System.out.println("largest: "+result);
    }


}
