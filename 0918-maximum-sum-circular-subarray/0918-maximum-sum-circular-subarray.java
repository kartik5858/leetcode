class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int max = Integer.MIN_VALUE,min=Integer.MAX_VALUE,sum = 0,cursum = 0,minsum = 0;
        for(int i = 0; i < nums.length; i++){
            sum += nums[i];
            cursum += nums[i];
            minsum += nums[i];
            max = Math.max(max,cursum);
            min = Math.min(min,minsum);
            if(cursum < 0)
                cursum = 0;
            if(minsum > 0)
                minsum = 0;
        }
        System.out.print(max+" "+ min+" "+sum);
        if(sum==minsum)
            return max;
        return Math.max(max,(sum-min));
    }
}