class Solution {
    public boolean checkGoodInteger(int n) {
        
        int sum1=0,sum2=0;
        int num = n;
        while(num != 0){
            
            sum1 += num%10;
            sum2 += Math.pow(num%10,2);
            num/=10;
        }
        if(sum2-sum1>=50){
            return true;
        }
        return false;
    }
}