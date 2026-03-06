package day4_medium_nps;

import java.util.Scanner;

public class SumOfNthSmallestLargest {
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
        System.out.print("Enter largest nth value: ");
        int n_L = sc.nextInt();
        System.out.print("Enter smallest nth value: ");
        int n_S = sc.nextInt();
        int result = nthLargestElement(num, n_L)+NthSmallest(num,n_S);
        System.out.println("sum: "+result);
	}

}
/*Enter a number: 12345
Enter largest nth value: 1
Enter smallest nth value: 1
sum: 6*/