package chapter2patterns;

public class CharacterDiamond {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 3;
		char k='A';
        for (int i = 1; i <= n; i++) {
            for (int j = i; j < n; j++) {
                System.out.print(" ");
            }
            
            for (int j = 1; j <= (2 * i - 1); j++) {
                System.out.print(k+" ");
                
            }
            k++;
            System.out.println();
        }
        	k-=2;
        for (int i = n - 1; i >= 1; i--) {
            for (int j = n; j > i; j--) {
                System.out.print(" ");
            }
            
            for (int j = 1; j <= (2 * i - 1); j++) {
                System.out.print(k+" ");
                
            }
            	k--;
            System.out.println();
        }
	}

}
