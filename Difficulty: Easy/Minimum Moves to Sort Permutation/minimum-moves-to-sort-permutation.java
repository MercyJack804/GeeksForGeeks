class Solution {

    public int minMoves(int[] arr) {

        int n = arr.length;

        // pos[value] = position of value in the array
        int[] pos = new int[n + 1];

        for (int i = 0; i < n; i++) {
            pos[arr[i]] = i;
        }

        int longest = 1;
        int current = 1;

        for (int value = 2; value <= n; value++) {

            if (pos[value] > pos[value - 1]) {
                current++;
            } else {
                current = 1;
            }

            longest = Math.max(longest, current);
        }

        return n - longest;
    }
}