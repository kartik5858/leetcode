class Solution {
    public int firstMatchingIndex(String s) {
        int min = Integer.MAX_VALUE;
        boolean check = true;
        for(int i = 0; i < s.length(); i++){
            if(s.charAt(i)==s.charAt(s.length()-i-1)){
                min = Math.min(i,min);
                check = false;
                break;
            }
        }
        if(check){
            return -1;
        }
        return min;
    }
}