package day3_string_programs;

import java.util.Scanner;

public class DuplicateCharacters {
	public static void duplicates(String str) {
		char[] ch=str.toCharArray();
		boolean visited[]=new boolean[str.length()];
		for(int i=0;i<ch.length;i++) {
			if(!visited[i]) {
				int count=0;
				for(int j=i;j<ch.length;j++) {
					if(ch[i]==ch[j]) {
						visited[j]=true;
						count++;
					}
				}
				if(count>1) {
					System.out.println(ch[i]);
				}
			}
		}
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String str=sc.next();
		duplicates(str);
	}

}
