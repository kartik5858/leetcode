class Solution {
    public String reversePrefix(String word, char ch) {
        StringBuilder sb = new StringBuilder("");
        int index = 0;
        boolean check = true;
        for(int i = 0; i < word.length(); i++){
            if(word.charAt(i) == ch){
                index = i;
                check = false;
                break;
            }
            sb = sb.append(word.charAt(i));
        }
        if(check){
            return sb.toString();
        }
        sb = sb.append(ch);
        sb = sb.reverse();
        for(int i = index+1; i < word.length(); i++){
            sb=sb.append(word.charAt(i));
        }
        return sb.toString();
    }
}