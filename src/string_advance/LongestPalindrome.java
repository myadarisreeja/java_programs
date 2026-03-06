package string_advance;

import java.util.Scanner;

public class LongestPalindrome {
	public static int lps(String s) {
        int n = s.length();
        int[][] dp = new int[n][n];

        // each char alone is length 1
        for (int i = 0; i < n; i++) {
            dp[i][i] = 1;
        }

        // fill DP from bottom to top
        for (int len = 2; len <= n; len++) {
            for (int i = 0; i <= n - len; i++) {
                int j = i + len - 1;

                if (s.charAt(i) == s.charAt(j)) {
                    if (len == 2)
                        dp[i][j] = 2;
                    else
                        dp[i][j] = 2 + dp[i + 1][j - 1];
                } else {
                    dp[i][j] = dp[i + 1][j];
                    if (dp[i][j - 1] > dp[i][j])
                        dp[i][j] = dp[i][j - 1];
                }
            }
        }

        return dp[0][n - 1];
    }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter  string1: ");
        String str1 = sc.nextLine();
        System.out.println(lps(str1));
	}

}
