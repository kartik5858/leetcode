class Solution {
    public boolean checkGoodInteger(int n) {
        List<Integer> list = new ArrayList<>();
        int sum1=0,sum2=0;
        int num = n;
        while(num != 0){
            list.add(num%10);
            num/=10;
        }
        for(int i = 0; i < list.size(); i++){
            sum1 += list.get(i);
            sum2 += list.get(i)*list.get(i);
        }
        if(sum2-sum1>=50){
            return true;
        }
        return false;
    }
}