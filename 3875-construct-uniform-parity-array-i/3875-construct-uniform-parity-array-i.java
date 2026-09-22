class Solution {
    public boolean uniformArray(int[] nums) {
        int[] arr = new int[nums.length];
        int check = 0,check2=0;
        
        outer:
        for(int i = 0; i < nums.length; i++){
            boolean isit = true;
            
             if(nums[i]%2 == 1){
                    arr[i] = nums[i];
           
                    continue;
                }
            for(int j = 0; j < nums.length; j++){
                if(i==j)
                    continue;
               if( Math.abs(nums[i]-nums[j]) % 2 == 1){
                    arr[i] = nums[i]-nums[j];
                    isit = false;
                    
                    break;
               }
            }
            if(isit){
                check = 1;
                break outer;
            }
            
        }   
     
        outer2:
            for(int i = 0; i < nums.length; i++){
                boolean isit = true;
                if(nums[i]%2 == 0){
                    arr[i] = nums[i];
                    continue;
                }
            for(int j = 0; j < nums.length; j++){
                if(i==j)
                    continue;
                if( Math.abs(nums[i]-nums[j]) % 2 == 0){
                    arr[i] = nums[i]-nums[j];
                    isit = false;
                    break;
                    }
                }
                if(isit){
                    check2 = 1;
                    break outer2;
                }
            }
        
        if(check == 0 || check2 == 0){
            return true;
        }
        return false;
    }
}