import java.util.*;

class Solution {

    public int maxArea(int[][] mat) {

        int n = mat.length;
        int m = mat[0].length;

        int[] height = new int[m];
        int maxArea = 0;

        for (int i = 0; i < n; i++) {

            // Build histogram heights for current row
            for (int j = 0; j < m; j++) {

                if (mat[i][j] == 1) {
                    height[j]++;
                } else {
                    height[j] = 0;
                }
            }

            // Copy heights and sort
            int[] sorted = height.clone();
            Arrays.sort(sorted);

            // Process from largest to smallest
            for (int j = 0; j < m; j++) {

                int h = sorted[m - 1 - j];

                // j + 1 columns have at least height h
                int area = h * (j + 1);

                maxArea = Math.max(maxArea, area);
            }
        }

        return maxArea;
    }
}