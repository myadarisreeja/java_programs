package level3_num_adv;

import java.util.Scanner;

public class AutomorphicNth {
	public static boolean isAutomorphic(int n) {
		int square=n*n;
		int temp=n;
		int position=1;
		while(temp!=0) {
			position=position*10;
			temp=temp/10;
		}
		if(square%position==n) {
			return true;
		}
		return false;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter nth position");
		int nth=sc.nextInt();
		int i=1;
		while(nth!=0) {
			if(isAutomorphic(i)) nth--;
			if(nth!=0) i++;
		}
		System.out.println(i);		
	}

}
