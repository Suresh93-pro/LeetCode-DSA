class Solution {
    public boolean checkValid(int[][] matrix) {
        int n = matrix.length;
        for (int i = 0; i < n; i++) {
            if (!isvalid(matrix[i], n)) {
                return false;
            }
        }
        for (int j = 0; j < n; j++) {
            int[] cols = new int[n];
            for (int i = 0; i < n; i++) {
                cols[i] = matrix[i][j];
            }
            if (!isvalid(cols, n)) {
                return false;
            }
        }
        return true;
    }

    private boolean isvalid(int[] mat, int n) {
        boolean[] ans = new boolean[n + 1];
        for (int num : mat) {
            if (num < 1 || num > n || ans[num]) {
                return false;
            }
            ans[num] = true;

        }
        return true;
    }
}