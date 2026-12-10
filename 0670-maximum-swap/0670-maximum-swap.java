class Solution {
    public int maximumSwap(int num) {
        int dig =(int) Math.log10(num)+1,ans=0,ind=0;
        if(num==0)
            return 0;
        int[] arr = new int[dig];
        for(int i = dig-1;i>=0;i--){
            arr[i] = num%10;
            num/=10;
        }
        outer:
        for(int i = 0 ; i < dig-1; i++){
            int max = -999;
            for(int j = i+1; j < dig; j++){
                if(arr[j] > arr[i] && arr[j] >= max){
                    max = arr[j];
                    ind=j;
                }
            }
            if(max > -999){
           
                arr[ind] = arr[i];
                arr[i] = max;
                break outer; 
            }
        }
        for(int i = 0 ; i < dig; i++){
          
            ans = arr[i]+ans*10;
        }

        return ans;
    }
}