class Solution {
    public int countElements(int[] nums) {
       int count = 0;
        for(int i = 0; i < nums.length; i++){
            boolean check = false,flag = false;
            for(int j = 0; j < nums.length; j++){
                if(nums[i] > nums[j]){
                    flag = true;
                }if(nums[i] < nums[j]){
                    check = true;
                }
                if(check && flag){
                    count++;
                    break;
                }
            }
        }
        return count;
    }
}