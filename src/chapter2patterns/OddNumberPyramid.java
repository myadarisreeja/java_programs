package chapter2patterns;

public class OddNumberPyramid {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num=1;
		for(int i=1;i<=5;i++) {
			for (int s = 1; s <= 5 - i; s++) {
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
