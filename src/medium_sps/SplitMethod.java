package medium_sps;

import java.util.Scanner;

public class SplitMethod {
	public static void split(String str) {
		char[]ch=str.toCharArray();
		String result="";
		for(int i=0;i<ch.length;i++) {
			if(ch[i]==' ') {
				System.out.println(result);
				result="";
			}
		    else {
				result+=ch[i];
		   }
		}
		System.out.println(result);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        System.out.println("Enter string:");
        String str = sc.nextLine();
        split(str);
	}

}
