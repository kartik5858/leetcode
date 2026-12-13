class Solution {
    public boolean judgeCircle(String moves) {
        HashSet<String> set = new HashSet<>();
        set.add("0,0");
        int x = 0,y=0;
        for(int i = 0; i < moves.length(); i++){
            if(moves.charAt(i) == 'R'){
                x++;            
            }else if(moves.charAt(i) == 'L'){
                x--;
            }else if(moves.charAt(i) == 'U'){
                y++;
            }else
                y--;
        }
        return (x==0 && y==0);
    }
}