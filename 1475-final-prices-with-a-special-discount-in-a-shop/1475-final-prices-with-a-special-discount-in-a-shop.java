class Solution {
    public int[] finalPrices(int[] prices) {
        int[] arr = new int[prices.length];
        for(int i = 0; i < arr.length; i++){
            boolean isit = true;
            for(int j = i+1; j < arr.length; j++){
                if(prices[i] >= prices[j]){
                    arr[i] = prices[i] - prices[j];
                    isit = false;
                    break;
                }
            }
            if(isit)
                arr[i] = prices[i];
        }
        return arr;
    }
}