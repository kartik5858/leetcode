class Solution {
    public int countWords(String[] words1, String[] words2) {
        HashMap<String,Integer> map = new HashMap<>();
        HashSet<String> set = new HashSet<>();
        HashSet<String> set1 = new HashSet<>();
        int count = 0;
        for(String num : words1){
            map.put(num,map.getOrDefault(num,0)+1);
            set.add(num);
        }
         for(String num : words2){
            set1.add(num);
            map.put(num,map.getOrDefault(num,0)+1);
        }
        for(String num : map.keySet()){
            if((map.get(num) == 2) && (set.contains(num) && set1.contains(num))){
                count++;
            }
        }

        return count;
    }
}