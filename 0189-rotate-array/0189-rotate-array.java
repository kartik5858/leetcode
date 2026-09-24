class Solution {
    public void rotate(int[] nums, int k) {
        int[] arr = new int[nums.length];
        if(k >= nums.length){
            k = k%nums.length;
        }
       
        for(int i = 0,j=0; i < k || j < (nums.length-k); i++,j++){
            if(i < k)
                arr[i] = nums[nums.length - k + i];
            if(j < nums.length - k)
                arr[i+k] = nums[j];
        }
            for(int i = 0; i < nums.length; i++){
                nums[i] = arr[i];
            }
    }
}