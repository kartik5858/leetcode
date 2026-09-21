class Solution {
    public int reverse(int x) {
        int num=0,rev=0;
       while(x!=0){
            num = x%10;
            x /=10; 
            if(rev > Integer.MAX_VALUE/10)
                return 0;
            else if(rev < Integer.MIN_VALUE/10)
                return 0;
            rev = rev*10 + num;     
       }
     return rev;
    }
}