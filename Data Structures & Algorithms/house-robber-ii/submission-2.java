class Solution {
    int[] dp;
    private int f(int[] nums, int i, int j){
        if(j < i) return 0;
        if(i == j) return nums[j];
        if(dp[j] != -1) return dp[j];
        int take = nums[j] + f(nums, i, j-2);
        int skip = f(nums, i, j-1);
        return dp[j] = Math.max(take, skip);
    }
    public int rob(int[] nums) {
        int n = nums.length;
        if(n == 1) return nums[0];
        dp = new int[n];
        Arrays.fill(dp, -1);
        int first = f(nums, 1, n-1);
        Arrays.fill(dp, -1);
        int second = f(nums, 0, n-2);
        return Math.max(first, second);
    }
}
