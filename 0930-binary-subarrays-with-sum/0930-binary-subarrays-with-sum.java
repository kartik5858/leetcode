class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        int[] arr = new int[nums.length];
        int count = 0;
        arr[0] = nums[0];
        for(int i = 1; i < nums.length; i++){
            arr[i] += arr[i-1] + nums[i];
        }
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i = 0; i < nums.length; i++){
            int val = arr[i] - goal;
            if(arr[i] == goal){
                count++;
            }
            if(map.containsKey(val))
                count+=map.get(val);

            if(map.containsKey(arr[i])){
                map.put(arr[i],map.get(arr[i])+1);
            }else
                map.put(arr[i],1);
        }
        return count;
    }
}