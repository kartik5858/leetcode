class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int[] arr = new int[2*nums.length];
        for(int i = 0; i < nums.length; i++){
            arr[i] = nums[i];
            arr[nums.length+i] = nums[i];
        }
        for(int i = 0 ; i < nums.length; i++){
            boolean isit = true;
            for(int j = i+1; j < arr.length; j++){
                if(nums[i] < arr[j]){
                    nums[i] = arr[j];
                    isit = false;
                    break; 
                }
            }
            if(isit)
                nums[i] = -1;
        }
        return nums;
    }
}