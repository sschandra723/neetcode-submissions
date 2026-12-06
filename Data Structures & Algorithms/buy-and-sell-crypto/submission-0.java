class Solution {
    public int maxProfit(int[] prices) {
        int min=Integer.MAX_VALUE;
        int maxProfit=0;
        for(int i=0;i<prices.length;i++){
            if(min>prices[i]){
                min=prices[i];
            }
            int x=prices[i]-min;
            if(maxProfit<x){
                maxProfit=x;
            }
        }
        return maxProfit;
    }
}
