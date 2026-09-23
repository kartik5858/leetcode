class Solution {
    public int maxAbsoluteSum(int[] nums) {
        int maxsum = Integer.MIN_VALUE,cursum = 0,min = Integer.MAX_VALUE,sum = 0;
        for(int i = 0; i < nums.length; i++){
            cursum += nums[i];
            sum+= nums[i];
            maxsum = Math.max(maxsum,cursum);
            min = Math.min(min,sum);
            if(sum > 0){
                sum = 0;
            }
            if(cursum < 0)
                cursum = 0;
        }
        if(Math.abs(min) > maxsum)
            return Math.abs(min);
        return maxsum;
    }
}