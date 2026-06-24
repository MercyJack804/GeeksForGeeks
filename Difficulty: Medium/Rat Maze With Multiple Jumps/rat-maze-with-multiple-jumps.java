import java.util.*;

class Solution {

    public ArrayList<ArrayList<Integer>> shortestDist(int[][] mat) {

        int n = mat.length;
        int[][] path = new int[n][n];
        int[][] dp = new int[n][n];

        if (!dfs(0, 0, mat, path, dp, n)) {
            ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
            ArrayList<Integer> row = new ArrayList<>();
            row.add(-1);
            ans.add(row);
            return ans;
        }

        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            ArrayList<Integer> row = new ArrayList<>();

            for (int j = 0; j < n; j++) {
                row.add(path[i][j]);
            }

            ans.add(row);
        }

        return ans;
    }

    boolean dfs(int i, int j, int[][] mat, int[][] path, int[][] dp, int n) {

        if (i < 0 || j < 0 || i >= n || j >= n)
            return false;

        if (i == n - 1 && j == n - 1) {
            path[i][j] = 1;
            return true;
        }

        if (mat[i][j] == 0)
            return false;

        if (dp[i][j] == -1)
            return false;

        path[i][j] = 1;

        int jump = mat[i][j];

        for (int k = 1; k <= jump; k++) {

            // Right first for same jump length
            if (dfs(i, j + k, mat, path, dp, n)) {
                dp[i][j] = 1;
                return true;
            }

            if (dfs(i + k, j, mat, path, dp, n)) {
                dp[i][j] = 1;
                return true;
            }
        }

        path[i][j] = 0;
        dp[i][j] = -1;

        return false;
    }
}