import java.util.ArrayList;

class Solution {
    /**
     * Finds all n-digit numbers whose digits are strictly increasing.
     * 
     * @param n The number of digits required.
     * @return An ArrayList containing all valid increasing numbers.
     */
    public static ArrayList<Integer> increasingNumbers(int n) {
        ArrayList<Integer> ans = new ArrayList<>();
        
        // Handle single-digit edge case where 0 is included
        if (n == 1) {
            ans.add(0);
        }
        
        // Strictly increasing n-digit numbers can only start from 1 through 9
        for (int i = 1; i <= 9; i++) {
            solve(n - 1, i, i, ans);
        }
        
        return ans;
    }
    
    /**
     * Backtracking helper method to generate combinations recursively.
     */
    private static void solve(int remainingDigits, int lastDigit, int cur, ArrayList<Integer> ans) {
        // Base case: No more digits left to place, add full number to answers
        if (remainingDigits == 0) {
            ans.add(cur);
            return;
        }
        
        // Next digit must be strictly greater than the last digit used
        for (int i = lastDigit + 1; i <= 9; i++) {
            solve(remainingDigits - 1, i, cur * 10 + i, ans);
        }
    }
}
