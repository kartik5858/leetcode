class Solution {
    public int digitFrequencyScore(int n) {
        ArrayList<Integer> list = new ArrayList<>();
        int count = 0, sum =0;
        while(n!=0){
            list.add(n%10);
            n/=10;
        }
        for(int i = 0; i <= 9; i++){
            for(int j = 0; j < list.size() ;j++){
                if(i==list.get(j)){
                    count++;
                }
                sum += count*i;
                count=0;
                
            }
        }
        return sum;
    }
}