class Solution {
    public String rev(String t){
        StringBuilder sb = new StringBuilder(t);
        return sb.reverse().toString();
     }
    public String reverseWords(String s) {
        String[] arr = s.split("\\s+");
        String g = "";
        for(int i = 0; i < arr.length; i++){
            g += rev(arr[i]);
            if(i < arr.length-1){
                g+=" ";
            }
        }
        return g;
    }
}