package level3_num_adv;

import java.util.Scanner;

public class SunnyNth {
	public static boolean isSunny(int n) {
		int Num=n+1;
		for(int i=1;i<=n;i++) {
			if(i*i==Num) {
				return true;
			}
		}
		return false;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
       Scanner sc=new Scanner(System.in);
       System.out.println("enter the nth position");
       int nth=sc.nextInt();
       int i=1;
       while(nth!=0) {
    	   if(isSunny(i)) nth--;
    	   if(nth!=0) i++;
       }
       System.out.println(i);
	}

}
