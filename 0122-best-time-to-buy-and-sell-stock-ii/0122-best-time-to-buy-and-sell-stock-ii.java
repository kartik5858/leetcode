class Solution {
    public int maxProfit(int[] prices) {
        int first=0,second=0,profit=0;
        for(int i = 0; i < prices.length-1; i++){
            first = prices[i];
            second = prices[i+1];
            if(second-first > 0){
                profit += second-first;
            }
        }
        return profit;
    }
}