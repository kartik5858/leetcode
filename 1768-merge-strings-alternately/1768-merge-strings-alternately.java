class Solution {
    public String mergeAlternately(String word1, String word2) {
        StringBuilder sb = new StringBuilder("");
        for(int i = 0; i < Math.min(word1.length(),word2.length()); i++){
            sb=sb.append(word1.charAt(i));
            sb=sb.append(word2.charAt(i));
        }
        for(int i =  Math.min(word1.length(),word2.length()); i <  Math.max(word1.length(),word2.length()); i++){
            if(word1.length() > i){
                sb=sb.append(word1.charAt(i));
            }else
                sb=sb.append(word2.charAt(i));
        }
        return sb.toString();
    }
}