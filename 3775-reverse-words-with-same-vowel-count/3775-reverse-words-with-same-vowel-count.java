class Solution {
    public int vowel(String t){
         int count = 0;
        for(int i = 0; i < t.length(); i++){
            if(t.charAt(i) == 'a' || t.charAt(i) == 'e' || t.charAt(i) == 'i' || t.charAt(i) == 'o' || t.charAt(i) == 'u' ){
                count++;
            }
        }
        return count;
    }
    public String rev(String t){
        StringBuilder sb = new StringBuilder(t);
        return sb.reverse().toString();
    }
    public String reverseWords(String s) {
        String[] arr = s.split("\\s+");
        int count = vowel(arr[0]);
        for(int i = 1; i < arr.length; i++){
            if(vowel(arr[i]) == count){
                arr[i] = rev(arr[i]);
            }
        }
        StringBuilder sb = new StringBuilder();

        for(int i = 0; i < arr.length; i++){
        sb.append(arr[i]);
        if( i < arr.length-1)
            sb.append(" ");
        }

        return sb.toString();
    }
}