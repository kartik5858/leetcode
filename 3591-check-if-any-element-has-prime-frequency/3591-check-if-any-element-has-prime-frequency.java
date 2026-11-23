class Solution {
    public boolean checkPrimeFrequency(int[] nums) {
        HashMap<Integer,Integer> map = new HashMap<>();
        boolean check = false;
        for(int num : nums){
            map.put(num,map.getOrDefault(num,0)+1);
        }
        if(map.size() == nums.length){
            return false;
        }
        for(int num : map.keySet()){
            if(map.get(num) == 2){
                return true;
            }
            if(map.get(num) != 1){
            check = true;
            }
            for(int i = 2; i < map.get(num); i++ ){
                if(map.get(num)%i == 0){
                    check = false;
                    break;
                }
            }
            if(check){
                return true;
            }
        }
        
        return false;
    }
}