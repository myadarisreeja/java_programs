package level3_num_adv;

import java.util.Scanner;

public class MegaPrimeNth {
	public static boolean isprime(int n) {
		int count=0;
		for(int i=1;i<=n;i++) {
			if(n%i==0) {
				count++;
			}
		}
		return count==2;
	}
	public static boolean megaprime(int n) {
		if(!isprime(n)) {
			return false;
		}
			int temp=n;
			while(temp!=0) {
				int rem=temp%10;
				if(!isprime(rem)) {
					return false;
				}
				temp=temp/10;
			}
		
		return true;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int nth=sc.nextInt();
		int i=1;
		while(nth!=0) {
			if(megaprime(i)) nth--;
			if(nth!=0) i++;
		}
		System.out.println(i);
	}

}
