class Solution {
    public boolean isMonotonic(int[] nums) {
        int[] arr = new int[nums.length];
        for(int i = 0; i < nums.length; i++){
            arr[i] = nums[i];
        }
        Arrays.sort(arr);
        int isit = 0,hmm=0;
        for(int i = 0; i < nums.length; i++){
            if(arr[i] != nums[i]){
                isit = 1;
                break;
            }
        }
        for(int i = 0; i < nums.length; i++){
            if(arr[nums.length-1-i] != nums[i]){
                hmm = 1;
                break;
            }
        }
        if(isit == 0 || hmm == 0)
            return true;

        return false;
    }
}