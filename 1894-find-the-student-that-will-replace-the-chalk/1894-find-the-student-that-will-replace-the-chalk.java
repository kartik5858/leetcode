class Solution {
    public int chalkReplacer(int[] chalk, int k) {
        int i = 0,index = 0;

        while(k >= 0){
           if(k == chalk[i]){
            if(i == chalk.length-1){
                index = 0;
            }else
                index = i+1;
            break;
           }
            if(k < chalk[i] ){
                index = i;
                return index;
            } k -= chalk[i];       
            i++;
              if(i==chalk.length){
                i=0;
            }
        }
        return index;
    }
}