import java.util.*;

class Solution {
    public ArrayList<ArrayList<Integer>> searchWord(char[][] mat, String word) {

        int n = mat.length;
        int m = mat[0].length;
        int k = word.length();

        ArrayList<ArrayList<Integer>> ans = new ArrayList<ArrayList<Integer>>();

        // 8 possible directions
        int[] dr = {-1, -1, -1, 0, 0, 1, 1, 1};
        int[] dc = {-1, 0, 1, -1, 1, -1, 0, 1};

        // Check every cell
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                // First character must match
                if (mat[i][j] != word.charAt(0)) {
                    continue;
                }

                // Try all 8 directions
                for (int d = 0; d < 8; d++) {

                    boolean found = true;

                    for (int p = 1; p < k; p++) {

                        int r = i + p * dr[d];
                        int c = j + p * dc[d];

                        // Outside grid
                        if (r < 0 || r >= n || c < 0 || c >= m) {
                            found = false;
                            break;
                        }

                        // Character does not match
                        if (mat[r][c] != word.charAt(p)) {
                            found = false;
                            break;
                        }
                    }

                    if (found) {
                        ArrayList<Integer> pos = new ArrayList<Integer>();
                        pos.add(i);
                        pos.add(j);

                        ans.add(pos);

                        // Important:
                        // Same starting cell should be added only once,
                        // even if the word occurs in multiple directions.
                        break;
                    }
                }
            }
        }

        return ans;
    }
}