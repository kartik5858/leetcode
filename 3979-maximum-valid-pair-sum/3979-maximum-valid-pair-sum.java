class Solution {
    public int maxValidPairSum(int[] nums, int k) {
        int max = Integer.MIN_VALUE,left = 0;
        for(int i = k; i < nums.length; i++){
            
            left = Math.max(left,nums[i-k]);
            max = Math.max(max,left+nums[i]);
        }
        return max;
    }
}