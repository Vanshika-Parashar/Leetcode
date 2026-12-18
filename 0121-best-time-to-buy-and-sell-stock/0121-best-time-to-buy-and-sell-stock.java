class Solution {
    public int maxProfit(int[] prices) {
        int n=prices.length;
        int max=0;
        int price=prices[0];
        for(int i=1;i<n;i++){
           int profit=prices[i]-price;
           max=Math.max(profit,max);
           if(prices[i]<price)price=prices[i];
           }
        return max;
    }
}