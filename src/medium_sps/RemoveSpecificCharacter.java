package medium_sps;

import java.util.Scanner;

public class RemoveSpecificCharacter {
	public static void removeCharacter(String str,int n) {
		int index=n-1;
		char[] ch=str.toCharArray();
		for(int i=0;i<ch.length;i++) {
			if(i!=index) {
				System.out.print(ch[i]);
			}
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        System.out.println("Enter string:");
        String str = sc.nextLine();
        int n=sc.nextInt();
        removeCharacter(str,n);
	}

}
