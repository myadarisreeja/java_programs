package chapter2patterns;

public class EvenNumberPyramid {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num=2;
		for(int i=1;i<=5;i++) {
			for (int j = 1; j <= 5 - i; j++) {
                System.out.print(" ");
            }
			for(int j=1;j<=i;j++) {
				System.out.print(num+" ");
				num++;
				num=num+1;
			}
			System.out.println();
		}
	}

}
