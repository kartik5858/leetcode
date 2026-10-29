class Solution {
    public int minimumCost(int[] cost) {
        Arrays.sort(cost);
        int sum=0,count=0;
        for(int i = cost.length-1; i >=0 ; i--){
            sum+=cost[i];
                count++;
            if(count==2){
                count=0;
                i--;
            }
            
        }
        return sum;
    }
}