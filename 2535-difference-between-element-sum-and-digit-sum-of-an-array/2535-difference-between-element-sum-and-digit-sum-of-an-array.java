class Solution {
    public int differenceOfSum(int[] nums) {
        int sum = 0, sum2 = 0;
        for(int i = 0; i < nums.length; i++){
            sum+=nums[i];
            int n = nums[i];
            if(n >= 10 ){
                while(n != 0){
                    sum2 += n%10;
                    n /= 10;
                    }
                }
            else 
                sum2 += n;
            
        }
        return Math.abs(sum-sum2);
    }
}