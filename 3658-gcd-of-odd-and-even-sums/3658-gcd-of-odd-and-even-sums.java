class Solution {
    public int gcdOfOddEvenSums(int n) {
        int even = 0,odd=0;
        for(int i = 1; i <= 2*n;i++){
            if(i%2==1){
                odd+=i;
            }else{
                even+=i;
            }
        }
        while(even != 0 && odd!=0){
            if(even>odd){
                even %= odd; 
            }else
                odd %= even;
        }
        if(even == 0)
            return odd;
        return even;
    }
}