class Solution {
    public int maxProfit(int[] prices) {
        int prev=prices[0];
        int diff=0;
        for(int i=1; i<prices.length;i++){
            if(prev<prices[i]){
                diff = diff + (prices[i] - prev);
            }
                prev=prices[i];
        }
        return diff;
        
    }
}
