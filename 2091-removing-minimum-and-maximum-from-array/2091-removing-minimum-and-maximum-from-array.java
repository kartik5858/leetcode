class Solution {
    public int minimumDeletions(int[] nums) {
        if(nums.length == 1){
            return 1;
        }
        int ind1 = -1,ind2=-1;
        int max = Integer.MIN_VALUE,min = Integer.MAX_VALUE;
        for(int i = 0; i < nums.length; i++){
            if(max<nums[i]){
                max = nums[i];
                ind1 = i;
            }
            if(min > nums[i]){
                min = nums[i];
                ind2 = i;
            }
        }
        int left = Math.min(ind1,ind2);
        int right = Math.max(ind1,ind2);
        int a  = right+1;
        int b = nums.length-left;
        int c = left+1+nums.length-right;
        return Math.min(a,Math.min(b,c));
    }
}