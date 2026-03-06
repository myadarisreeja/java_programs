package adavance_pattern;

public class ZigzagNumberPatternSquare {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=1;
		for(int i=1;i<=4;i++) {
			if(i%2!=0) {
			for(int j=1;j<=4;j++) {
				System.out.print(n+" ");
				n++;
			}
			}
				
				else {
					n=n+4-1;
					for(int j=1;j<=4;j++) {
						System.out.print(n+" ");
						n--;
					}
					n=n+4+1;
				}
			System.out.println();
			}
			
		}

}
