class Solution {
    public String mostCommonWord(String paragraph, String[] banned) {
        paragraph = paragraph.toLowerCase();
        paragraph = paragraph.replaceAll("[^a-z ]", " ");
        String[] arr = paragraph.split("\\s+");
        String s = "";
        HashMap<String,Integer> map = new HashMap<>();
        for(int i = 0; i < arr.length; i++){
            if(map.containsKey(arr[i]))
                map.put(arr[i],map.get(arr[i])+1);
            else
                map.put(arr[i],1);
        }
        for(int i = 0; i < banned.length; i++){
            if(map.containsKey(banned[i])){
                map.remove(banned[i]);
            }
        }
        int maxfreq = 0;    
        for(Map.Entry<String,Integer> entry : map.entrySet()){
            if(entry.getValue() > maxfreq){
                maxfreq = entry.getValue();
                s = entry.getKey();
            }    
        }
        return s;
    }
}