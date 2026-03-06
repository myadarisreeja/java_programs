package level3_num_adv;

import java.util.Scanner;

public class PrimeNth {
	public static boolean isPrime(int n) {
		int count=0;
		for(int i=1;i<=n;i++) {
			if(n%i==0) {
				count++;
			}
		}
		return count==2;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int nth=sc.nextInt();
		int i=1;
		while(nth!=0) {
			if(isPrime(i)) nth--;
			if(nth!=0) i++;
		}
		System.out.println(i);
	}

}
