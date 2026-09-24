class Solution {
    public int smallestIndex(int[] nums) {
     for(int i = 0; i < nums.length; i++){
        int n = nums[i],sum = 0;
        while(n!=0){
            int m = n%10;
            sum+=m;
            n /=10;
        }
        if(sum == i)
            return i;
        } 
        return -1;  
    }
}