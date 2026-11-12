class Solution {
    public int longestMonotonicSubarray(int[] nums) {
        int countI = 0,countD=0,maxcountD=-1, maxcountI=-1;
        if(nums.length==1)
            return 1;
        for(int i = 1; i < nums.length; i++){
            if(nums[i] < nums[i-1]){
                countD++;
            }else 
                countD = 0;
                maxcountD = Math.max(countD,maxcountD);
        }
         for(int i = 0; i < nums.length-1; i++){
            if(nums[i] < nums[i+1]){
                countI++;
            }else 
                countI = 0;
                maxcountI = Math.max(countI,maxcountI);
        }
        return Math.max(maxcountI+1,maxcountD+1);
    }
}