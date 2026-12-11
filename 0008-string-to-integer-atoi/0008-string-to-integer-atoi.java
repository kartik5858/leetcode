class Solution {
    public int myAtoi(String s) {
        StringBuilder sb = new StringBuilder("");
        String t = s.trim();
        int sign = 1;
        for(int i = 0; i < t.length(); i++){
            char ch = t.charAt(i);
            if(t.charAt(i) == '-' && i == 0 ){
                sign = -1;  
                 
            }else if(ch==' '|| ch=='.'){
                break;
            }else if(ch=='+' && i==0){
                continue;
            }else if(Character.isLetter(ch) || ch == '-' || ch=='+' && i!=0){
                break;
            }else if(sb.isEmpty() && ch == '0'){
                continue;
            }else{
                System.out.print("Stage 1"); 
                sb=sb.append(ch);
            }
        }
        String p = sb.toString();
        if(sb.isEmpty()){
            return 0;
        }
        int ans = 0;
        for(int i = 0; i < p.length(); i++){
            if(ans > Integer.MAX_VALUE/10 && sign == 1 || (sign==1 &&ans == Integer.MAX_VALUE/10 &&  p.charAt(i)-'0' > 7)){
                return Integer.MAX_VALUE;
            }else if((sign*ans < Integer.MIN_VALUE/10) || (sign*ans == Integer.MIN_VALUE/10 && p.charAt(i)-'0' > 8)){
                return Integer.MIN_VALUE;
            }
                ans = (p.charAt(i)-'0') + ans*10;
        }
     
        return sign*ans;
    }
}