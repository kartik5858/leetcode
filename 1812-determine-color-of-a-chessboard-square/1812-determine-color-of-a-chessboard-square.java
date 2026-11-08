class Solution {
    public boolean squareIsWhite(String s) {
        
        if(s.charAt(0)=='a' && (s.charAt(1)-'0')%2==0)
            return true;
        if(s.charAt(0)=='b' && (s.charAt(1)-'0')%2==1)
            return true;
        if(s.charAt(0)=='c' && (s.charAt(1)-'0')%2==0)
            return true;
        if(s.charAt(0)=='d' && (s.charAt(1)-'0')%2==1)
            return true;
        if(s.charAt(0)=='e' && (s.charAt(1)-'0')%2==0)
            return true;
        if(s.charAt(0)=='f' && (s.charAt(1)-'0')%2==1)
            return true;
        if(s.charAt(0)=='g' && (s.charAt(1)-'0')%2==0)
            return true;
        if(s.charAt(0)=='h' && (s.charAt(1)-'0')%2==1)
            return true;

        return false;
    }
}