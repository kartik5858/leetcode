class Solution {
    public int[] fairCandySwap(int[] nums1, int[] nums2) {
        int sumA = 0,sumB = 0;
        for(int i = 0; i < nums1.length; i++ ){
            sumA += nums1[i];  
        }
        for(int i = 0; i < nums2.length; i++ ){
            sumB += nums2[i];  
        }
        int diff = Math.abs(sumA-sumB);
        int[] arr = new int[2];
        outer:
        for(int i = 0; i < nums1.length; i++){
            for(int j = 0; j < nums2.length; j++){
                if(sumA > sumB){
                    if((sumA-sumB)/2 == nums1[i]-nums2[j] ){
                        arr[0] = nums1[i];
                        arr[1] = nums2[j];
                        break outer;
                    }
                }else{
                    if((sumB-sumA)/2 == nums2[j]-nums1[i] ){
                        arr[0] = nums1[i];
                        arr[1] = nums2[j];
                        break outer;
                    }
                }

            }
        }
        return arr;
    }
}