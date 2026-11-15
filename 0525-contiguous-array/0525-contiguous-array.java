class Solution {
    public int findMaxLength(int[] nums) {
        int[] arr = new int[nums.length+1];
        arr[0] = 0;
          for(int i = 1; i <= nums.length; i++){
            if(nums[i-1]==0){
                nums[i-1]=-1;
            }
            int val = nums[i-1];
            arr[i] = arr[i-1] + val;
        }
        HashMap<Integer,Integer> map = new HashMap<>();
        int size = 0;
        for(int i = 0; i < arr.length; i++){
            int val = arr[i];
            if(map.containsKey(val)){
                 size = Math.max(size, i-map.get(val));
            }else
                map.put(val,i);  
        } 
        return size;
    }
}