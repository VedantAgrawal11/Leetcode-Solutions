class Solution {
    public int maxProfit(int[] prices) {
        int a = 0;
        int b = 0;
        int maxProfit = 0;
        while(b < prices.length) {
            int profit = prices[b]-prices[a];
            if(profit < 0) {
                a = b;
            }
            maxProfit = Math.max(maxProfit, profit);
            b++;
        }
        return maxProfit;
    }
}
