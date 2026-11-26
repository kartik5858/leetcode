class Solution {
    public boolean backspaceCompare(String s, String t) {
     Stack<Character> st = new Stack<>();
     Stack<Character> st1 = new Stack<>();
     StringBuilder sb = new StringBuilder("");
     StringBuilder sb1 = new StringBuilder("");
     for(int i = 0; i < s.length(); i++){
        if(s.charAt(i) == '#' && !st.isEmpty()){
            st.pop();
        }else{
            if(s.charAt(i)!='#')
                st.push(s.charAt(i));
            }
        }
        for(int i = 0; i < t.length(); i++){
            if(t.charAt(i) == '#' && !st1.isEmpty()){
                st1.pop();
            }else{
                if(t.charAt(i)!='#')
                    st1.push(t.charAt(i));
            }
        }  
         for(char ch : st){
            sb = sb.append(ch);
         }
         for(char ch : st1){
            sb1 = sb1.append(ch);
         }
        
        return sb.toString().equals(sb1.toString());
    } 
}