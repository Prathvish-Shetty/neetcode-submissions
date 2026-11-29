class Solution {
    int[] dp;
    private int f(int[] nums, int i){
        if(i < 0) return 0;
        if(i == 0) return nums[i];
        if(dp[i] != -1) return dp[i];
        int take = nums[i] + f(nums, i-2);
        int skip = f(nums, i-1);
        return dp[i] = Math.max(take, skip);
    }
    public int rob(int[] nums) {
        dp = new int[nums.length];
        Arrays.fill(dp, -1);
        return f(nums, nums.length-1);
    }
}
