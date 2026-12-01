class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int m = matrix.length, n = matrix[0].length;
        int l = 0, r = m * n - 1;
        while (l <= r) {
            int mi = l + (r - l) / 2;
            int x = mi / n, y = mi % n;
            if (matrix[x][y] == target)
                return true;
            else if (matrix[x][y] < target)
                l = mi + 1;
            else
                r = mi - 1;
        }
        return false;
    }
}