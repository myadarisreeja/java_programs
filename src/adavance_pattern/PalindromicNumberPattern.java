package adavance_pattern;

public class PalindromicNumberPattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int star=1;
		int space=5-1;
		for(int i=1;i<=5;i++) {
			for(int j=1;j<=space;j++) {
				System.out.print("  ");
			}
			int n=1;
			for(int k=1;k<=star;k++) {
				if(k<=star/2) {
					System.out.print(n++ +" ");
				}
				else {
					System.out.print(n-- +" ");
				}
			}
			System.out.println();
			space--;
			star=star+2;
		}
	}

}
