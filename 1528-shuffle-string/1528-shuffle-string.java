class Solution {
    public String restoreString(String s, int[] indices) {
        char[] arr = s.toCharArray();
        char[] nums = new char[arr.length];
        for(int i = 0; i < nums.length; i++){
            
                nums[indices[i]] = arr[i];
            
        }
        return new String(nums);
    }
}