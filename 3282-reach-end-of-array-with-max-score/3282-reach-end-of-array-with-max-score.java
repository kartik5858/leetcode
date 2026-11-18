class Solution {
    public long findMaximumScore(List<Integer> nums) {
        long sum = 0;
        int start = nums.get(0),index = 0;
        for(int i = 1; i < nums.size(); i++){
            if(nums.get(i) > start ){
                
                sum +=(long)(i-index)*start;
                start = nums.get(i);
                index = i;
            }else if(i==nums.size()-1){
                sum+=(long)(i-index)*start;
            }
        }
        return sum;
    }
}