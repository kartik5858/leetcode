class Solution {
    public boolean lemonadeChange(int[] bills) {
        int count1=0,count2=0,count3=0;
        for(int i = 0; i < bills.length; i++ ){
            if(bills[i] == 5)
                count1++;
            else if(bills[i] == 10){
                count2++;
                count1--;
            }
            else if(bills[i] == 20){ 
                count3++;
                if(count2 > 0 && count1 > 0) {
                   count2--;
                   count1--; 
                }else if(count1 >= 3){
                    count1 -= 3;
                }else 
                    return false;
            }
        }
        if(count1 < 0){
            return false;
        }
        return true; 
    }
}