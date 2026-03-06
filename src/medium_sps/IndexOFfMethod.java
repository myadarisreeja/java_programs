package medium_sps;

import java.util.Scanner;

public class IndexOFfMethod {
	public static int Indexof(String str,char character) {
		char[]ch=str.toCharArray();
		
		for(int i=0;i<ch.length;i++) {
			if(ch[i]==character) {
				return i;
			}
		}
		return -1;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        System.out.println("Enter string:");
        String str = sc.nextLine();
        char character=sc.next().charAt(0);
        System.out.println(Indexof(str,character));
	}

}
