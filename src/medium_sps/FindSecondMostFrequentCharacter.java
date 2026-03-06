package medium_sps;

import java.util.Scanner;

public class FindSecondMostFrequentCharacter {
	public static char secondMostFrequent(String str) {
		char ch[]=str.toCharArray();
		int first=0;
		int second=0;
		char firstMax='\0';
		char secondMax='\0';
		boolean[] visited=new boolean[str.length()];
		for(int i=0;i<ch.length;i++) {
			if(!visited[i] ){
				int count=0;
				for(int j=0;j<str.length();j++) {
					if(str.charAt(i)==str.charAt(j)) {
						visited[j]=true;
						count++;
					}
				}
				if(count>first) {
					second=first;
					secondMax=firstMax;
					first=count;
					firstMax=str.charAt(i);	
				}
				else if(count>second && count<first) {
					second=count;
					secondMax=ch[i];
				}
			}
		}
		return secondMax;	
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        System.out.println("Enter string:");
        String str = sc.nextLine();
        System.out.println( secondMostFrequent(str));
	}

}
