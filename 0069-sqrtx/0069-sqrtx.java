class Solution {
    public int mySqrt(int x) {
         int root = 0;
        while ((root + 1) <= x / (root + 1)) {
        root++;
        }
        return root;
    }
}