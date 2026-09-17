class Solution {
    public int totalMoney(int n) {
        int sum = 0;
        int count = 1,c2=1; 
        for(int i = 1; i <= n; i++){
            if(i%7 == 1 && i !=1){
                c2++;
                count = c2;
            }
            
            sum+=count; 
            
            System.out.print(count+" ");
            count++;
        }
        return sum;
    }
}