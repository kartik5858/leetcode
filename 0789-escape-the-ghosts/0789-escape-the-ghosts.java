class Solution {
    public boolean escapeGhosts(int[][] ghosts, int[] target) {
        int min = Integer.MAX_VALUE;
        for(int i = 0; i < ghosts.length; i++){
            int gd = 0;
            for(int j = 0;j < 2; j++){
                gd+=Math.abs(target[j]-ghosts[i][j]);
            }
            if(gd<min){
                min = gd;
            }
        }
        return !(min <= (Math.abs(target[0])+Math.abs(target[1])));
    }
}