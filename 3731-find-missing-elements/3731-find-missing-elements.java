class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        ArrayList<Integer> list = new ArrayList<>();
        HashSet<Integer> set = new HashSet<>();
        int min = Integer.MAX_VALUE,max =Integer.MIN_VALUE;
        for(int i = 0; i < nums.length; i++){
            min = Math.min(min,nums[i]);
            max = Math.max(max,nums[i]);
            set.add(nums[i]);
        }
        int[] arr = new int[(max-min+1)];
        for(int i = 0; i < arr.length; i++ ){
            arr[i] = i+min;
        }
        for(int i = 0; i < arr.length; i++){
            if(!set.contains(arr[i])){
                list.add(arr[i]);
            }
        }
        return list;
    }
}