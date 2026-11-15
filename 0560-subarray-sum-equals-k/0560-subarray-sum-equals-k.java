class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int[] arr = new int[nums.length];
        int count = 0;
        arr[0] = nums[0];
        for(int i = 1; i < nums.length; i++){
            arr[i] = arr[i-1]+nums[i];
        }
        for(int i = 0; i < arr.length; i++){
            if(arr[i] == k)
                count++;
            int val = arr[i] - k;
            if(map.containsKey(val)){  
                count += map.get(val);
            }
            if(map.containsKey(arr[i])){
                map.put(arr[i],map.get(arr[i])+1);
            }else
                map.put(arr[i],1);
        }
        return count;
    }
}