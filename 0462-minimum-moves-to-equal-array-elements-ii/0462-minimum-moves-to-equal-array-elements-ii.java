class Solution {
    public int minMoves2(int[] nums) {
        Arrays.sort(nums);
        int count = 0,len = nums.length, z = 0;
        if(len%2 == 0){
        z = nums[len/2];
            for(int i = 0;i < len ; i++){
                if(nums[i]!= z){
                    count+=Math.abs(nums[i]-z);
                }                
            }
        }
        else{
            z=nums[(len-1)/2];
             for(int i = 0;i < len ; i++){
                if(nums[i]!= z){
                    count+=Math.abs(nums[i]-z);
                } 
            }
        }
        return count;
    }
}