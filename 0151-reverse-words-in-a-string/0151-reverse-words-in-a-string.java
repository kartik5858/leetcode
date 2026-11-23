class Solution {
    public String reverseWords(String s) {
        StringBuilder sb = new StringBuilder("");
        String[] arr = s.trim().split("\\s+");
        for(int i = 0; i < arr.length; i++){
            sb = sb.append(arr[arr.length-i-1]);
            if(i != arr.length-1){
               sb = sb.append(" ");
            }
        }
        
        return sb.toString();
    }
}