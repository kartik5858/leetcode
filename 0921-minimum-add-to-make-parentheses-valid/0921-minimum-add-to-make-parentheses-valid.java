class Solution {
    public int minAddToMakeValid(String s) {
        HashMap<Character,Integer> map = new HashMap<>();
       
       /* for(int i = 0; i < s.length(); i++){
            if(map.containsKey(s.charAt(i)))
                map.put(s.charAt(i),map.get(s.charAt(i))+1);
            else
                map.put(s.charAt(i),1);
        }*/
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