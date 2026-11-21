class Solution {
    public long[] sumOfThree(long num) {
        long[] arr = new long[3];
        if(num%3 != 0){
            return new long[0];
        }
        long n = (num-3)/3;
        arr[0] = n;
        arr[1] = n+1;
        arr[2] = n+2;
        return arr;
    }
}
       