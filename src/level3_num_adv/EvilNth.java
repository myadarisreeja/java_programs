package level3_num_adv;

import java.util.Scanner;

public class EvilNth {
	public static boolean isEvil(int n) {
		int temp=n;
		int count=0;
		while(temp!=0) {
			int rem=temp%2;
			if(rem==1) {
				count++;
			}
			temp=temp/2;
		}
		return count%2==0;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter nth position");
		int nth=sc.nextInt();
		int i=1;
		while(nth!=0) {
			if(isEvil(i)) nth--;
			if(nth!=0) i++;
		}
		System.out.println(i);
	}

}
