package chapter2patterns;

public class AlphabetPyramid {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		for(int i=1;i<=5;i++) {
			for (int j = 1; j <= 5 - i; j++) {
                System.out.print(" ");
            }
			char k='A';
            for (int j = 1; j <= i; j++) {
                System.out.print(k);
                k++;
            }
                k-=2;
            for (int j = i - 1; j >= 1; j--) {
                System.out.print(k);
               k--;
            }
			System.out.println();
		}
	}

}


/*  A 
   ABA 
  ABCBA 
 ABCDCBA 
ABCDEDCBA */