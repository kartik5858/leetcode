class Solution {
    public boolean isPathCrossing(String path) {
        int x =0,y=0;
        HashSet<String> set = new HashSet<>();
        set.add("0,0");
        
        for(int i = 0; i < path.length(); i++){
            if(path.charAt(i) == 'N'){
                y++;
            }else if(path.charAt(i) == 'S'){
                y--;
            }else if(path.charAt(i) == 'W'){
                x--;
            }else{
                x++;
            }
            String cord = x+","+y;
            if(set.contains(cord)){
                return true;
            }
            set.add(cord);
        }
        return false;
    }
}