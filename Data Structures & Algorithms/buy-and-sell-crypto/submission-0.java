class Solution {
    public int maxProfit(int[] prices) {
        int minSoFar =prices[0]; 
        int ans =0;
        for(int i=1; i<prices.length; i++){
            int profit = prices[i] - minSoFar;
            ans = Math.max(ans, profit);
            minSoFar = Math.min(minSoFar, prices[i]);
        }
        return ans;
    }
}
