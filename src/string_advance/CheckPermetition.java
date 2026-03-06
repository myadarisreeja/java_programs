package string_advance;

import java.util.Scanner;

public class CheckPermetition {
	public static boolean isPermutation(String s1, String s2) {

        if (s1.length() != s2.length())
            return false;
       for(int i=0;i<s1.length();i++) {
    	   char ch=s1.charAt(i);
    	   int  count1=0;
           int count2=0;
    	   for(int j=0;j<s1.length();j++) {
    		   if(s1.charAt(j)==ch) 
    			   count1++;
    		   
    	   }
    	   for(int j=0;j<s2.length();j++) {
    		   if(s2.charAt(j)==ch) 
    			   count2++;  
    	   }
    	   if(count1!=count2) {
    		   return false;
    	   }
       }
       
	   return true;
        // all counts balanced → permutation
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter  string1: ");
        String str1 = sc.nextLine();
        System.out.print("Enter  string2: ");
        String str2 = sc.nextLine();
        System.out.println(isPermutation(str1,str2));
	}

}
/*Two strings are permutations of each other if:

They contain exactly the same characters

With exactly the same frequency

But possibly in different order*/