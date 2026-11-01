class Solution {
    public int findKthPositive(int[] arr, int k) {
        HashSet<Integer> set = new HashSet<>();
        int[] nums = new int[1001+k];
        for(int i = 0; i < arr.length; i++){
            set.add(arr[i]);
        }
        int count = 0;
        for(int i = 0; i < 1001+k; i++){
            nums[i] = i+1;
        }
        int j = 0,res=0;
        while(count != k){
            if(!set.contains(nums[j])){
                count++;
                res = nums[j];
            }
            j++;
        }
        return res;
    }
}