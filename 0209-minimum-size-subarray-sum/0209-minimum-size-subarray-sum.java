class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int len = Integer.MAX_VALUE,sum=0;
       
        int left = 0,i=0;
       while(i<nums.length){
            if(sum < target){
                sum+=nums[i];
                i++;;
            }
            else if(sum >= target){
                 len = Math.min(len,i-left);
                System.out.println(sum);
                sum-=nums[left];
                left++;     
            }      
        }
         while (sum >= target) {
            len = Math.min(len, i - left);
            sum -= nums[left];
            left++;
        }
        if(len==Integer.MAX_VALUE)
            return 0;
        return len;
    }
}