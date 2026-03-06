package medium_sps;

import java.util.Scanner;

public class FrequencyOfEachWordString{
	public static void frequency(String str){
		String[] words = str.split(" ");
		boolean[] visited = new boolean[words.length];
        for (int i = 0; i < words.length; i++){
        	if (visited[i]) continue; 

            int count = 1;
            for (int j = i + 1; j < words.length; j++) {
                if (words[i].equalsIgnoreCase(words[j])) {
                    count++;
                    visited[j] = true;
                }
            }

            System.out.println(words[i] + " → count is: " + count);
        }
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        System.out.println("Enter string:");
        String str = sc.nextLine();
        frequency(str);
	}

}
