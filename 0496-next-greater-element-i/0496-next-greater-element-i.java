class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int[] arr = new int[nums1.length];
        for(int i = 0; i < nums1.length; i++){
            boolean isit = true;
            for(int j = 0; j < nums2.length;  j++){
                if(nums1[i] == nums2[j]){
                    int k = j;
                    while(k < nums2.length ){
                        if(nums2[k] > nums1[i]){
                            arr[i] = nums2[k];
                            isit = false;
                            break;
                        }
                        k++;
                    }
                    break;
                }
            }
            if(isit){
                arr[i] = -1;
            }
        }
       return arr;
    }
}