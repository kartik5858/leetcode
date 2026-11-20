class Solution {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        HashSet<Integer> set = new HashSet<>();
        HashSet<Integer> set1 = new HashSet<>();
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        List<Integer> list1 = new ArrayList<>();
        for(int i = 0; i < nums1.length; i++){
            set.add(nums1[i]);
        }
        for(int i = 0; i < nums2.length; i++){
            set1.add(nums2[i]);

        }
        for(int num : set){
            if(!set1.contains(num)){
                list.add(num);
            }
        }
        ans.add(list);
        
        for(int num : set1){
            if(!set.contains(num)){
                list1.add(num);
            }
        }
        ans.add(list1);
        return ans;
    }
}