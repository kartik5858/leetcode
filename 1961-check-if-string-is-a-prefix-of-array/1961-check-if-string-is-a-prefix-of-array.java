class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder("");
        for(int i = 0; i < words.length; i++){
            if(sb.length() < s.length()){
                sb = sb.append(words[i]);
                if(sb.toString().equals(s)){
                    return true;
                }
            }else
                break;
        }
        return false;
    }
}