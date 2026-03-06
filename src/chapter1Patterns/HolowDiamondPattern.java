package chapter1Patterns;

public class HolowDiamondPattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		for(int i=1;i<=5;i++) {
			for(int j=1;j<=5-i;j++) {
				System.out.print(" "+" ");
			}
			for(int j=1;j<=2*i-1;j++) {
				if(j==1 || j==2*i-1) {
				System.out.print("*"+" ");
				}
				else System.out.print(" "+" ");
			}
			System.out.println();
		}
		for(int i=5-1;i>=1;i--) {
			for(int j=1;j<=5-i;j++) {
				System.out.print(" "+" ");
			}
			for(int j=1;j<=2*i-1;j++) {
				if(j==1 || j==2*i-1) {
				System.out.print("*"+" ");
				}
				else System.out.print(" "+" ");
			}
			System.out.println();

		}
	}

}
