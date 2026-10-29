class Solution {
    public boolean checkGoodInteger(int n) {
        List<Integer> list = new ArrayList<>();
        int sum1=0,sum2=0;
        int num = n,i=0;
        while(num != 0){
            list.add(num%10);
            num/=10;
            sum1 += list.get(i);
            sum2 += Math.pow(list.get(i),2);
            i++;
        }
        if(sum2-sum1>=50){
            return true;
        }
        return false;
    }
}