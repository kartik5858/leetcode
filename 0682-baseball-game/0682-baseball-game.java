class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> st = new Stack<>();
        for(int i = 0; i < operations.length; i++){
           if(!operations[i].equals("D") && !operations[i].equals("C") && !operations[i].equals("+") ){
            st.push(Integer.valueOf(operations[i]));
           } 
            
           if(operations[i].equals("C")){
                st.pop();
           }else if(operations[i].equals("D")){
            int num = (st.get(st.size()-1)*2);
            st.push(num);
           }else if(operations[i].equals("+")){
            int sum = st.get(st.size()-1)+st.get(st.size()-2); 
            st.push(sum);
           }
        }
       
        int sum = 0;
        for(int i = 0; i < st.size(); i++){
            sum += st.get(i);
        }
        return sum;
    }
}