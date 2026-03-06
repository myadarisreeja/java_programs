package medium_sps;

import java.util.Scanner;

public class FirstNonRepeatedCharacter {
	public static void nonRepeated(String str) {
        char[] ch = str.toCharArray();
        for(int i = 0; i < ch.length; i++) {
            boolean isrepeated = false; 
            for(int j = 0; j < ch.length; j++) {
                if(i != j && ch[i] == ch[j]) {
                    isrepeated = true;
                    break;
                }
            }
            if (!isrepeated) {
                System.out.println("First non-repeated character: " + ch[i]);
                return; 
            }
        }

        System.out.println("No non-repeated character found");
    }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        System.out.println("Enter string:");
        String str = sc.nextLine();
        nonRepeated(str);
	}

}
