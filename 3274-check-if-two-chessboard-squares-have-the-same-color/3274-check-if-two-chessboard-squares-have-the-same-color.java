class Solution {
    public boolean checkTwoChessboards(String s, String s1) {
        int white = 0;
        int black = 0;
        if(s.charAt(0)=='a' && (s.charAt(1)-'0')%2==0)
            white = 1;
        else if(s.charAt(0)=='b' && (s.charAt(1)-'0')%2==1)
           white = 1;
        else if(s.charAt(0)=='c' && (s.charAt(1)-'0')%2==0)
            white = 1;
        else if(s.charAt(0)=='d' && (s.charAt(1)-'0')%2==1)
            white = 1;
        else if(s.charAt(0)=='e' && (s.charAt(1)-'0')%2==0)
            white =1;
        else if(s.charAt(0)=='f' && (s.charAt(1)-'0')%2==1)
            white =1;
        else if(s.charAt(0)=='g' && (s.charAt(1)-'0')%2==0)
            white =1;
        else if(s.charAt(0)=='h' && (s.charAt(1)-'0')%2==1)
            white =1;

        if(s1.charAt(0)=='a' && (s1.charAt(1)-'0')%2==0)
            black = 1;
        else if(s1.charAt(0)=='b' && (s1.charAt(1)-'0')%2==1)
            black = 1;
        else if(s1.charAt(0)=='c' && (s1.charAt(1)-'0')%2==0)
            black = 1;
        else if(s1.charAt(0)=='d' && (s1.charAt(1)-'0')%2==1)
            black = 1;
        else if(s1.charAt(0)=='e' && (s1.charAt(1)-'0')%2==0)
            black = 1;
        else if(s1.charAt(0)=='f' && (s1.charAt(1)-'0')%2==1)
            black = 1;
        else if(s1.charAt(0)=='g' && (s1.charAt(1)-'0')%2==0)
            black = 1;
        else if(s1.charAt(0)=='h' && (s1.charAt(1)-'0')%2==1)
            black = 1;
        if(white == black){
            return true;
        }
        return false;
    }
}