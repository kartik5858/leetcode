class Solution {
    public int mostFrequentEven(int[] nums) {
        ArrayList<Integer> list = new ArrayList<>();
        HashSet<Integer>  set = new HashSet<>();
        int count1=1,count2=0,temp=0;
        for(int i = 0; i < nums.length; i++){
            if(nums[i]%2==0){
                list.add(nums[i]);
            }
        }
        if(list.size() == 0){
            return -1;
        }
        Collections.sort(list);
        for(int i = 0; i < list.size(); i++){
            if(!set.contains(list.get(i))){
                set.add(list.get(i));
                count1 = 1;
            }else
                count1++;

            if(count1 > count2 ){
                temp = list.get(i);
            }
            count2 = Math.max(count1,count2);
        }
        System.out.print(list);
        return temp;
    }
}