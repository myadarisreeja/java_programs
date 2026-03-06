package string_advance;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class GroupAnagram {
	public static boolean isAnagram(String str1, String str2) {
        if (str1.length() != str2.length()) return false;
        str1=str1.toLowerCase();
        str2=str2.toLowerCase();
        char ch1[]=str1.toCharArray();
        char ch2[]=str2.toCharArray();
        Arrays.sort(ch1);
        Arrays.sort(ch2);
        for(int i=0;i<ch1.length;i++) {
        	if(ch1[i]!=ch2[i])return false;
        }
        return true;
    }

    public static List<List<String>> group(String[] strs) {
        List<List<String>> groups = new ArrayList<>();
        for (int i = 0; i < strs.length; i++) {
            String word = strs[i];
            boolean placed = false;
            for (int g = 0; g < groups.size(); g++) {
                List<String> group = groups.get(g);
                if (isAnagram(word, group.get(0))) {
                    group.add(word);
                    placed = true;
                    break;
                }
            }
            if (!placed) {
                List<String> newGroup = new ArrayList<>();
                newGroup.add(word);
                groups.add(newGroup);
            }
        }

        return groups;
    }

    public static void main(String[] args) {
        String[] input = {"eat","tea","tan","ate","nat","bat"};
        System.out.println(group(input));
    }
}
