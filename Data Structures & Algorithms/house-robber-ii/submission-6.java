class Solution {
    private int f(int[] nums, int l, int r){
        int prev2 = nums[l], prev1 = Math.max(nums[l], nums[l+1]);
        for(int i = l+2; i <= r; i++){
            int cur = Math.max(prev1, nums[i]+prev2);
            prev2 = prev1;
            prev1 = cur;
        }
        return prev1;
    }
    public int rob(int[] nums) {
        int n = nums.length;
        if(n == 1) return nums[0];
        if(n == 2) return Math.max(nums[0], nums[1]);
        int ans1 = f(nums, 0, n-2);
        int ans2 = f(nums, 1, n-1);
        return Math.max(ans1, ans2);
    }
}
