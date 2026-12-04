class Solution {
    int[][] dp;
    private int f(int i, int j, String a, String b){
        if(i < 0 || j < 0) return 0;
        if(dp[i][j] != -1) return dp[i][j];
        if(a.charAt(i) == b.charAt(j)) return dp[i][j] = 1+f(i-1, j-1, a, b);
        else return dp[i][j] = Math.max(f(i-1, j, a, b), f(i, j-1, a, b));
    }
    public int longestCommonSubsequence(String text1, String text2) {
        int m = text1.length(), n = text2.length();
        dp = new int[m][n];
        for(int[] d : dp) Arrays.fill(d, -1);
        return f(m-1, n-1, text1, text2);
    }
}
