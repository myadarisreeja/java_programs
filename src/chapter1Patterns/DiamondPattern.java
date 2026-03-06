package chapter1Patterns;

public class DiamondPattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		for(int i=1;i<=5;i++) {
			for(int j=i;j<5;j++) {
				System.out.print(" "+" ");
			}
			for(int j=1;j<=i;j++) {
				System.out.print("*"+" ");
			}
			for(int j=1;j<i;j++) {
				System.out.print("*"+" ");
			}
			System.out.println();
		}
		for(int i=5-1;i>=1;i--) {
			for(int j=i;j<5;j++) {
				System.out.print(" "+" ");
			}
			for(int j=1;j<=i;j++) {
				System.out.print("*"+" ");
			}
			for(int j=1;j<i;j++) {
				System.out.print("*"+" ");
			}
			System.out.println();
		}
	}

}
