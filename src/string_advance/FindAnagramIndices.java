package string_advance;

import java.util.ArrayList;
import java.util.List;

public class FindAnagramIndices {
	public static List<Integer> findIndices(String s, String p) {

        List<Integer> result = new ArrayList<>();

        int[] need = new int[256];
        int[] window = new int[256];

        // count frequency of pattern
        for (int i = 0; i < p.length(); i++) {
            need[p.charAt(i)]++;
        }

        int left = 0;
        int count = 0;  // how many characters matched

        for (int right = 0; right < s.length(); right++) {

            char ch = s.charAt(right);
            window[ch]++;

            // if this char is needed and we did not exceed need
            if (need[ch] > 0 && window[ch] <= need[ch]) {
                count++;
            }

            // shrink to maintain window size = p.length
            if (right - left + 1 > p.length()) {
                char leftChar = s.charAt(left);
                if (need[leftChar] > 0 && window[leftChar] <= need[leftChar]) {
                    count--;
                }
                window[leftChar]--;
                left++;
            }

            // if total matched chars = pattern length → valid anagram
            if (count == p.length()) {
                result.add(left);
            }
        }

        return result;
    }

    public static void main(String[] args) {
        System.out.println(findIndices("cbaebabacd", "abc")); 
    }
}
