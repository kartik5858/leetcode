class Solution {
    public String[] uncommonFromSentences(String s1, String s2) {
        HashMap<String,Integer> map = new HashMap<>();
        List<String> list = new ArrayList<>();
        String[] arr = s1.split("\\s+");
        String[] arr1 = s2.split("\\s+");
        for(int i = 0; i < arr.length; i++){
            if(map.containsKey(arr[i]))
                map.put(arr[i],map.get(arr[i])+1);
            else
                map.put(arr[i],1);
        }
        for(int i = 0; i < arr1.length; i++){
            if(map.containsKey(arr1[i]))
                map.put(arr1[i],map.get(arr1[i])+1);
            else
                map.put(arr1[i],1);
        }
        for(Map.Entry<String,Integer> entry : map.entrySet()){
            if(entry.getValue()==1){
                list.add(entry.getKey());
            }
        }
        String[] arr2 = new String[list.size()];
        for(int i = 0; i < list.size(); i++){
                arr2[i] = list.get(i);
        }
        return arr2;
    }
}