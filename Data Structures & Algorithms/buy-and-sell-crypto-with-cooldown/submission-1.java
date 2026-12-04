class Solution {
    int[][] dp;
    private int f(int i, int canBuy, int[] prices){
        if(i >= prices.length) return 0;
        int profit = 0;
        if(dp[i][canBuy] != -1) return dp[i][canBuy];
        if(canBuy == 1){
            int notBuy = f(i+1, 1, prices);
            int buy = -prices[i] + f(i+1, 0, prices);
            profit = Math.max(notBuy, buy);
        } else{
            int notSell = f(i+1, 0, prices);
            int sell = f(i+2, 1, prices)+prices[i];
            profit = Math.max(notSell, sell);
        }
        return dp[i][canBuy] = profit;
    }
    public int maxProfit(int[] prices) {
        int n = prices.length;
        dp = new int[n][2];
        for(int[] d : dp){
            Arrays.fill(d, -1);
        }
        return f(0, 1, prices);
    }
}
