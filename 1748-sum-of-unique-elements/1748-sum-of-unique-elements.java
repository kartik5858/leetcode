class Solution {
    public int sumOfUnique(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        ArrayList<Integer> list = new ArrayList<>();
        ArrayList<Integer> list2 = new ArrayList<>();
        int sum = 0;
        for(int i = 0; i < nums.length; i++){
            if(!set.contains(nums[i])){
                set.add(nums[i]);
                list.add(nums[i]);
            }else {
                
                list2.add(nums[i]);
            }
        }
        for(int i = 0; i < list2.size(); i++) {
            if(list.contains(list2.get(i))){
                list.remove(Integer.valueOf(list2.get(i)));
            }
        }
        for(int i = 0; i < list.size(); i++){
            sum+=list.get(i);
        
        }
        return sum;
    }
}