class Solution {
    public int[] limitOccurrences(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        List<Integer> list = new ArrayList<>();
        for(int num : nums){
            map.put(num,map.getOrDefault(num,0)+1);
        }
        for(int num : map.keySet()){
            if(map.get(num) > k){
                map.put(num,k);
            }
        }
        for(int i = 0; i < nums.length; i++){
            if(map.get(nums[i]) > 0 ){
                list.add(nums[i]);
                map.put(nums[i],map.get(nums[i])-1);
            }
        }
        int[] arr = new int[list.size()];
        int i = 0;
        for(int num : list){
                arr[i++] = num;
        }
        return arr;
    }
}