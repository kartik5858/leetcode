class Solution {
    public int climbStairs(int n) {
        int step = 1;
        int sum = 0;
        int next = 0;
        for(int i = 0 ; i < n; i++ ){
            next=sum+step;
            sum = step;
            step = next;
        }
        return next;
    }
}