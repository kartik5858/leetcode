class Solution {
    public int[] asteroidCollision(int[] nums) {
        Stack<Integer> st = new Stack<>();
        
        for(int i = 0; i < nums.length; i++){
            boolean check = true;
            int curr = nums[i];
            while(!st.isEmpty() && st.peek() > 0 && check && curr < 0 ){
                if(st.peek() < -curr){
                    st.pop();
                }else if(st.peek() == -curr){
                    st.pop();
                    check = false;
                }else{
                    check = false;
                }
            }
            if(check){
                st.push(curr);
            }
        }
        int[] arr = new int[st.size()];
        int i =0;
        for(int num : st){
            arr[i++] = num;
        }
        return arr;
    }
}