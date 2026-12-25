class Solution {
    public long maxProduct(int[] nums) {
        int neg = 0;
        for(int i = 0; i < nums.length; i++){
            if(nums[i] < 0){
                nums[i]*=-1;
            }
        }
        Arrays.sort(nums);
        long pr=1;
        nums[nums.length-3] = 100000;
        for(int i = nums.length-3; i < nums.length; i++){
            pr*=nums[i];
        }
        return pr;
    }
}