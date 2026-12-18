class Solution {
    public int maxProfit(int[] prices) {
        int n=prices.length;
        int max=0;
        int price=prices[0];
        for(int i=1;i<n;i++){
            if(prices[i]<price){
                price=prices[i];
            }else{
                 max=Math.max(prices[i]-price,max);
            }
            
           
            
        }
        return max;
    }
}