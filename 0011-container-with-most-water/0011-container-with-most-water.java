class Solution {
    public int maxArea(int[] height) {
        int max = 0;
        int left = 0;
        int right = height.length-1;
            
            int max2 = 0;
            while(left<right){
                max2 = Math.min(height[left],height[right])*Math.abs(left-right);
                if(max < max2)
                    max = max2;                            
                if(height[left] < height[right]){
                    left++;
                }else
                  right--;
            }
        return max;
    }
}