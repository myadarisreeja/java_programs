package string_advance;

public class MinSubstring {
	public static String minWindow(String s, String t) {

        int[] need = new int[256];
        int[] have = new int[256];

        // count characters needed from t
        for (int i = 0; i < t.length(); i++) {
            need[t.charAt(i)]++;
        }

        int required = t.length();
        int left = 0, minLen = Integer.MAX_VALUE, start = 0;

        for (int right = 0; right < s.length(); right++) {

            char ch = s.charAt(right);

            // include current char
            have[ch]++;

            // matched a required char
            if (need[ch] > 0 && have[ch] <= need[ch]) {
                required--;
            }

            // when all chars matched → try to shrink
            while (required == 0) {

                // update minimum window
                int windowLen = right - left + 1;
                if (windowLen < minLen) {
                    minLen = windowLen;
                    start = left;
                }

                // shrink from left
                char leftChar = s.charAt(left);
                have[leftChar]--;

                // if removing left breaks condition
                if (need[leftChar] > 0 && have[leftChar] < need[leftChar]) {
                    required++;
                }

                left++;
            }
        }

        // no valid window
        if (minLen == Integer.MAX_VALUE) return "";

        return s.substring(start, start + minLen);
    }

    public static void main(String[] args) {
        System.out.println(minWindow("this is a test string", "tist"));
    }
}
