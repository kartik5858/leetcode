class Solution {
    public int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);
        int tem = 0,count = 0;
        for(int i = 0; i < g.length; i++){
            for(int j = tem; j < s.length; j++){
                if(g[i] <= s[j]){
                    count++;
                    tem = j+1;
                    break;
                }
            }
        }
        return count;
    }
}