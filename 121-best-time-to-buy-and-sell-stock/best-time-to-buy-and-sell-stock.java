class Solution {
    public int maxProfit(int[] prices) {
        int res = 0;
        int buyPrice =prices[0];
        for(int i = 1; i < prices.length; ++i){
            res = Math.max(res, prices[i]-buyPrice);
            buyPrice = Math.min(buyPrice, prices[i]);
        }
        return res;
    }
}