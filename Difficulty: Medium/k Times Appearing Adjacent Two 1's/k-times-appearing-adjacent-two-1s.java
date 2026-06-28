class Solution {

    static final int MOD = 1000000007;

    int countStrings(int n, int k) {

        long[][][] dp = new long[n + 1][k + 2][2];

        dp[1][0][0] = 1;
        dp[1][0][1] = 1;

        for (int len = 1; len < n; len++) {

            for (int cnt = 0; cnt <= k; cnt++) {

                // Last bit = 0

                dp[len + 1][cnt][0] =
                        (dp[len + 1][cnt][0] + dp[len][cnt][0]) % MOD;

                dp[len + 1][cnt][1] =
                        (dp[len + 1][cnt][1] + dp[len][cnt][0]) % MOD;

                // Last bit = 1

                dp[len + 1][cnt][0] =
                        (dp[len + 1][cnt][0] + dp[len][cnt][1]) % MOD;

                if (cnt + 1 <= k) {

                    dp[len + 1][cnt + 1][1] =
                            (dp[len + 1][cnt + 1][1] + dp[len][cnt][1]) % MOD;
                }
            }
        }

        return (int)((dp[n][k][0] + dp[n][k][1]) % MOD);
    }
}