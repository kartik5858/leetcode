class Solution {
    public int minimumAverageDifference(int[] nums) {
        long[] arr = new long[nums.length];
        int min = Integer.MAX_VALUE;
        arr[0] = nums[0];
        int ans = 0;
        int avg = 0;
        long check = nums[0];
        for(int i = 1; i < nums.length; i++){
            arr[i] += nums[i]+arr[i-1];
            check+=nums[i];
        }
        check /=nums.length;
        for(int i = 0; i < nums.length-1; i++){
          
            avg = (int)Math.abs((arr[i]/(i+1))-((arr[nums.length-1]-arr[i])/(nums.length-i-1)));
            if(avg < min ){
                min = avg;
                ans = i;
            }
        }
        if(check < min){
            return nums.length-1;
        }
        return ans;
    }
}