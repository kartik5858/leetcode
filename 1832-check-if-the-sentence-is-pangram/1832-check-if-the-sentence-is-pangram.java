class Solution {
    public boolean checkIfPangram(String sentence) {
        HashSet<Character> set = new HashSet<>();
        HashSet<Character> set2 = new HashSet<>();
        for(int i = 0; i < 26; i++){
            set.add((char)(97+i));
        }
        for(int i = 0; i < sentence.length(); i++){
            set2.add(sentence.charAt(i));
        }
        for(char ch : set){
            if(!set2.contains(ch)){
                return false;
            }
        }
        return true;
    }
}