class Solution {
    public int countPrefixes(String[] words, String s) {
        int count = 0;
        for(int i = 0; i < words.length; i++){
            boolean check = true;
            for(int j = 0; j < s.length() && j < words[i].length(); j++){
                if(   s.charAt(j) == words[i].charAt(j) && words[i].length() <= s.length()){
                    check = true; 
                }else{
                    check = false;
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