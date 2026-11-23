class Solution {
    public boolean asteroidsDestroyed(int mass, int[] nums) {
        Arrays.sort(nums);
        long sum = mass;
        for(int i = 0; i < nums.length; i++){
            if(sum < nums[i]){
                return false;
            }
            sum+=nums[i];
        }
        return true;
    }
}