class Solution {
    public int maxAscendingSum(int[] nums) {
        int sum = nums[0],max=-1;
        int si = 0,ei=0;
        for(int i = 1; i < nums.length; i++ ){
            
            if(nums[i] > nums[i-1]){
                sum+=nums[i];
            }else{
                max = Math.max(max,sum);
                sum = nums[i];
            }
            max = Math.max(max,sum);
        }
        return Math.max(max,sum);
    }
}