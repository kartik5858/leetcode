class Solution {
    public int maxArea(int[] arr) {
        Arrays.sort(arr);
        int area = 0;
        for(int i = arr.length-1; i > 1; i--){
            if(arr[i] >= arr[i-1]){
                area = arr[i] * arr[i-1];
            }
        }
    }
}