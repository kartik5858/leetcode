class Solution {
    public int findMaxK(int[] nums) {
        Arrays.sort(nums);
        int left = 0, right=nums.length-1;
        while(left < right){
            if(nums[left]*-1 == nums[right]){
                return nums[right];
            }
            if(nums[left]*(-1) > nums[right]){
                left++;
            }else if((nums[left]*-1) < nums[right]){
                right--;
            }
        }
        return -1;
    }
}