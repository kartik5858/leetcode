class Solution {
    public int firstUniqChar(String s) {
        HashMap<Character,Integer> map = new HashMap<>();
        int index = -1;
        char ch = ' ';
        for(int i = 0; i < s.length(); i++){
            if(map.containsKey(s.charAt(i)))
                map.put(s.charAt(i),map.get(s.charAt(i))+1);
            else
                map.put(s.charAt(i),1);
        }       
        for(int i = 0; i < s.length(); i++ ){
            if(map.get(s.charAt(i))==1){
                index = i;
                break;
            }
        }
        return index;
    }
}