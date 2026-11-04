class Solution {
    public int dominantIndex(int[] nums) {
        int max = -1;
        for(int i = 0; i < nums.length; i++){
            boolean flag = true;
            for(int j = 0; j < nums.length; j++){
                if(nums[j] != 0 && i!=j){
                    if(nums[i] < 2 * nums[j]){
                        flag = false;
                        break;
                    }
                }
            }
            if(flag){
                max = Math.max(max,nums[i]);
            }
        }
        for(int i = 0; i < nums.length; i++){
            if(max == nums[i])
                return i;
        }
        return -1;
    }
}