package string_advance;

public class MinInsertionPalindrome {
	public static int minInsertions(String s) {
        int n = s.length();
        int[][] dp = new int[n][n];

        // dp[i][j] = min insertions to make s[i..j] a palindrome

        for (int len = 2; len <= n; len++) {
            for (int i = 0; i <= n - len; i++) {

                int j = i + len - 1;

                if (s.charAt(i) == s.charAt(j)) {
                    dp[i][j] = dp[i + 1][j - 1];   // no insertion needed
                } else {
                    // one insertion either at left or right
                    int a = dp[i + 1][j];
                    int b = dp[i][j - 1];
                    dp[i][j] = (a < b) ? (a + 1) : (b + 1);
                }
            }
        }

        return dp[0][n - 1];
    }

    public static void main(String[] args) {
        System.out.println(minInsertions("abcda")); 
    }
}
