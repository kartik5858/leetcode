class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int len = nums1.length + nums2.length;
        int[] arr = new int[len];
        for(int i = 0;i < nums1.length; i++){
            arr[i] = nums1[i];
        }
        for(int i = 0;i < nums2.length; i++){
            arr[i+nums1.length] = nums2[i];
        }for(int i = 0;i < len; i++ ){
            for(int j = 0; j < len-i-1; j++){
                if(arr[j] > arr[j+1]){
                    int temp = arr[j+1];
                    arr[j+1] = arr[j];
                    arr[j] = temp;  
                }
            }
        }
                if(len%2 == 0)
                    return (double)(arr[len/2]+arr[(len/2)-1])/2;
                else 
                    return (double)arr[(len-1)/2];
    }
}