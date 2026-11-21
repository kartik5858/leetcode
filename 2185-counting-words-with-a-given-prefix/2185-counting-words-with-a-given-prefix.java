class Solution {
    public int prefixCount(String[] words, String pref) {
        int count = 0;
        
        for(int i = 0; i < words.length; i++){
            boolean check = false;
            for(int j = 0; j < pref.length() ; j++){
                if(j < words[i].length() && pref.charAt(j) == words[i].charAt(j)){
                    check = true;
                }else{
                    check = false;
                }
                if(!check){
                    break;
                }
            }
            if(check){
                count++;
            }
        }
        return count;
    }
}