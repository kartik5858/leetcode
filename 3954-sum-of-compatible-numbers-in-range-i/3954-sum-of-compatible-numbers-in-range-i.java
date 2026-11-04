class Solution {
    public int sumOfGoodIntegers(int n, int k) {
        int num = Math.max(1,n-k),sum = 0;
        while(num <= n+k ){
            if( (n & num) == 0){
                sum+=num;
            }
            num++;
        }
        return sum;
    }
}