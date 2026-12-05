class Solution {
    public boolean isHappy(int n) {
     HashSet<Integer> set = new HashSet<>();
     
     while(n != 1){
        int count = 0;
        int sum = 0;
        int temp;
        if(!set.contains(n))
            set.add(n);
        else
            return false;
        int m = n;
        while(m > 0 ){
            m /= 10;
            count++;
        }
        int[] arr = new int[count];
        for(int i = 0; i < count; i++ ){
           arr[i] = n%10;
            n /= 10; 
        }
        for(int i = 0; i < count; i++){
            sum += Math.pow(arr[i],2);
        }
        n = sum;
        }
    return true;
    }
}