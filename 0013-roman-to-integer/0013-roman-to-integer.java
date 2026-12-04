class Solution {
    public int romanToInt(String s) {
        HashMap<Character,Integer> map = new HashMap<>();
        int sum = 0;
        map.put('I',1);
        map.put('V',5);
        map.put('X',10);
        map.put('L',50);
        map.put('C',100);
        map.put('D',500);
        map.put('M',1000);
        for(int i = 0; i < s.length(); i++){
            if( i+1 < s.length() && s.charAt(i+1) == 'V' && s.charAt(i) == 'I'){
                sum+=4;
                i++;}
            else if(i+1 < s.length() && s.charAt(i+1) == 'X' && s.charAt(i) == 'I'){
                sum+=9;
                i++;}
            else if(i+1 < s.length() && s.charAt(i+1) == 'L' && s.charAt(i) == 'X'){
                sum+=40;
                i++;}
            else if(i+1 < s.length() && s.charAt(i+1) == 'C' && s.charAt(i) == 'X'){
                sum+=90;
                i++;}
            else if(i+1 < s.length() && s.charAt(i+1) == 'D' && s.charAt(i) == 'C'){
                sum+=400;
                i++;}
            else if(i+1 < s.length() && s.charAt(i+1) == 'M' && s.charAt(i) == 'C'){
                sum+=900;
                i++;}
            else
                sum+=map.get(s.charAt(i));
        }
        return sum;
    }
}