class Solution {
    private int f(int[] nums, int[] dp, int l, int r){
        dp[l] = nums[l];
        dp[l+1] = Math.max(nums[l], nums[l+1]);
        for(int i = l+2; i <= r; i++){
            dp[i] = Math.max(dp[i-1], nums[i]+dp[i-2]);
        }
        return dp[r];
    }
    public int rob(int[] nums) {
        int n = nums.length;
        if(n == 1) return nums[0];
        if(n == 2) return Math.max(nums[0], nums[1]);
        int[] dp = new int[n];
        int ans1 = f(nums, dp, 0, n-2);
        Arrays.fill(dp, 0);
        int ans2 = f(nums, dp, 1, n-1);
        return Math.max(ans1, ans2);
    }
}
