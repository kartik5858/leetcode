class Solution {
    public int singleNumber(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        ArrayList<Integer> list = new ArrayList<>();
        ArrayList<Integer> list2 = new ArrayList<>();
        int num = 0;
        for(int i = 0; i < nums.length; i++){
            if(!set.contains(nums[i])){
                set.add(nums[i]);
                list.add(nums[i]);
            }else
                list2.add(nums[i]);
        }
        for(int i = 0; i < list.size(); i++){
            if(!list2.contains(list.get(i))){
                num = list.get(i);
                break;
            } 
        }
        return num;
    }
}