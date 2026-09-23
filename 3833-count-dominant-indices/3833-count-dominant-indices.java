class Solution {
    public int dominantIndices(int[] nums) {
        int sum = 0,count=0;
        for( int j = 1; j < nums.length; j++){
                sum+=nums[j];
        }
        for(int i = 0; i < nums.length-1; i++){
            double average = (double)sum/(nums.length-i-1);
            if(nums[i] > average){
                count++;
            }
            sum -= nums[i+1];
        }
        return count;
    }
}