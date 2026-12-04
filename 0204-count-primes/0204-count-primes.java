class Solution {
    public int countPrimes(int n) {
        boolean[] check = new boolean[n+1];
        Arrays.fill(check,true);
        int count = 0;
        for(int i = 2; i < n; i++){
            if(check[i]){
                count++;
                for(int j = 2*i; j < n; j+=i ){
                    check[j] = false;
                }
            }
        }
        return count;
    }
}