package adavance_pattern;

public class AlphabetPalindromicPyramid {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int star=1;
		int space=5-1;
		for(int i=1;i<=5;i++) {
			for(int j=1;j<=space;j++) {
				System.out.print("  ");
			}
			char ch='A';
			for(int k=1;k<=star;k++) {
				if(k<=star/2) {
					System.out.print(ch++ +" ");
				}
				else {
					System.out.print(ch-- +" ");
				}
			}
			System.out.println();
			space--;
			star=star+2;
		}
	}

}

/*      A 
      A B A 
    A B C B A 
  A B C D C B A 
A B C D E D C B A */