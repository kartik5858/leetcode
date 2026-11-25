class Solution {
    public String reversePrefix(String s, int k) {
        StringBuilder sb = new StringBuilder("");
        int index = 0;
        boolean check = true;
        if(k==s.length()){
            return sb.append(s).reverse().toString();
        }
        for(int i = 0; i < s.length(); i++){
           if(i < k)
            sb = sb.append(s.charAt(i));
            else{
                sb = sb.reverse();
                break;
            }
        }for(int i = k ; i < s.length(); i++){
            sb = sb.append(s.charAt(i));
        }
        return sb.toString();
    }
}