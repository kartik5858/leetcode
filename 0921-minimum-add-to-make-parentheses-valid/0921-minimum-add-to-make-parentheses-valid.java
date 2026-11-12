class Solution {
    public int minAddToMakeValid(String s) {
        int n = 0,m=0;
        for(int i = 0; i < s.length(); i++){
            if(s.charAt(i) =='('){
                n++;
            }else
                if(n > 0){
                    n--;
                }else 
                    m++;
        }
        return m+n;
    }
}