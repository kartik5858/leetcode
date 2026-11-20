class Solution {
    public boolean checkString(String s) {
        boolean check = false;
        char[] arr = s.toCharArray();
        for(int i = 0; i < arr.length; i++){
            if(arr[i] == 'b'){
                check = true;
            }
            if(check && arr[i] == 'a'){
                return false;
            }
        }
        return true;
    }
}