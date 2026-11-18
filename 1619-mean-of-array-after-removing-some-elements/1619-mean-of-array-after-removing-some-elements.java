class Solution {
    public double trimMean(int[] nums) {
        Arrays.sort(nums);
        double mean=0;
        for(int i =(int)(nums.length*0.05); i < (int)(nums.length- nums.length*0.05); i++){
            mean+=nums[i];
        }
        return mean/(nums.length-(nums.length*0.1));
    }
}