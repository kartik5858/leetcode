class Solution {
    public List<Integer> findLonely(int[] nums) {
        HashMap<Integer,Integer> map = new HashMap<>();
        Set<Integer> set = new HashSet<>();
        List<Integer> list = new ArrayList<>();
        for(int num : nums){
            set.add(num);
            map.put(num,map.getOrDefault(num,0)+1);
        }
        for(int num : set){
            if(map.get(num) > 1)
                continue;
            if(map.containsKey(num-1) || map.containsKey(num+1)){
                continue;
            }else
                list.add(num);
        }
        return list;
    }
}