package chapter2patterns;

public class SquareNumbersColumns {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=4;
		for(int i=1;i<=n;i++) {
			int num=1;
			for(int j=1;j<=n;j++) {
				System.out.print(num+" ");
				num++;
			}
			System.out.println();
		}
	}

}
