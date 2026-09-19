class Solution {
    public boolean kLengthApart(int[] nums, int k) {
        int stop = 0,count=0,size = nums.length;
        for(int i = 0; i < nums.length; i++){
            if(nums[nums.length-1-i] == 0){
                size--;
            }else
                break;
        }
        for(int i = 0; i < nums.length; i++){
            if(nums[i] == 0){
                stop++;
            }else
                break;
        }
        
        for(int i = stop; i < size-1; i++){
            if(nums[i] == 1){
                count = 0 ;
            }else if(nums[i] == 0){
                count++;
            }
            for(int j = i+1;j < size; j++){
                if(nums[j] == 0){
                    count++;
                }else{
                    stop = j;
                    break;
                }
            }
            System.out.print(count+" ");
            if(count < k){
                return false;
            }
        }
        return true;
    }
}