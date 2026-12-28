class Solution {
    public boolean isPalindrome(int x) {
        int num=0,sum=0,h=x;
        boolean iscorrect = false; 
       
        while(x!=0){
            num=x%10;
            sum=sum*10+num;
            x=x/10;
        }
          if(sum==h){
          iscorrect=true;} 
          if(h<0)
          iscorrect =  false;       
        return iscorrect;
    }
}