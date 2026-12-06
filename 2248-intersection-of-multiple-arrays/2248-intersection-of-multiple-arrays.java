class Solution {
    public List<Integer> intersection(int[][] nums) {
        ArrayList<Integer> list = new ArrayList<>();
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i = 0; i < nums.length; i++){
            for(int j = 0; j < nums[i].length; j++){
                map.put(nums[i][j],map.getOrDefault(nums[i][j],0)+1);
            }
        }
        for(int num : map.keySet()){
            if(map.get(num) == nums.length){
                list.add(num);
            }
        }
        Collections.sort(list);
        return list;
    }
}