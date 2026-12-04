class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int[] front2 = new int[2], front1 = new int[2], cur = new int[2];
        for(int i = n-1; i >= 0; i--){
            cur[1] = Math.max(front1[1], -prices[i]+front1[0]);
            cur[0] = Math.max(front1[0], prices[i]+front2[1]);
            front2[0] = front1[0];
            front2[1] = front1[1];
            front1[0] = cur[0];
            front1[1] = cur[1]; 
        }
        return cur[1];
    }
}
