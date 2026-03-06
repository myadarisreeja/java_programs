package chapter2patterns;

public class InvertedAlphabetPyramid {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		for(int i=5;i>=1;i--) {
			for (int j = 5; j > i; j--) {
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
/*ABCDEDCBA 
   ABCDCBA 
    ABCBA 
     ABA
      A*/