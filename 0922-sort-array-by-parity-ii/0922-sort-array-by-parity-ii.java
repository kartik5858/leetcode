class Solution {
    public int[] sortArrayByParityII(int[] nums) {
        ArrayList<Integer> list = new ArrayList<>();
        ArrayList<Integer> list2 = new ArrayList<>();
        for(int i = 0; i < nums.length; i++){
            if(nums[i]%2==0 ){
                list.add(nums[i]);
            }else
                list2.add(nums[i]);
        }
        for(int i = 0,j=0,k=0; i < nums.length ; i++){
            if(i%2==0){
                nums[i] = list.get(j);
                j++;
            }
            else{
                nums[i] = list2.get(k);
                k++;
            }
        }
     
        return nums;
    }
}