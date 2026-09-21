class Solution {
    public int[] countBits(int n) {
        int[] arr = new int[n+1];

        for(int i = 0; i <= n; i++){
            int count = 0;
            arr[i] = i;
            while(arr[i] != 0){
                if(arr[i]%2==1){
                    count++;
                }
                arr[i] /= 2;
            }
            arr[i] = count;
        }
        return arr;
    }
}