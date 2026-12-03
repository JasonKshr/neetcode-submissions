class Solution {
    public int maxProfit(int[] prices) {
        int left = 0;
        int right = 0;

        int profit = 0;

        while(right < prices.length - 1){
            if(prices[left] > prices[right]){
                left = right;
            }
            profit = Math.max(profit, prices[right] - prices[left]);
            right++;
        }

        while(left < prices.length - 1){
            profit = Math.max(profit, prices[right] - prices[left]);
            left++;
        }

        return profit;
    }
}
