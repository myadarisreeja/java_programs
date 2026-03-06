package level3_num_adv;

import java.util.Scanner;

public class HarshadNth {
	public static boolean isharshad(int n) {
		int temp=n;
		int sum=0;
		while(temp!=0) {
			int rem=temp%10;
			sum+=rem;
			temp=temp/10;
		}
		
		return n%sum==0;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter nth position");
		int nth=sc.nextInt();
		int i=1;
		while(nth!=0) {
			if(isharshad(i)) nth--;
			if(nth!=0) i++;
		}
		System.out.println(i);
		sc.close();
	}

}
