class Solution {
    public int[] distributeCandies(int candies, int num_people) {
     int[] arr = new int[num_people];
    int j = 0,i=1;
    while(candies>0){
        int give = Math.min(candies, i);
        arr[j] += give;
        candies -= give;
        i++;
        j++;
        if(j==arr.length)
            j=0;
        }
        return arr;
    }
}