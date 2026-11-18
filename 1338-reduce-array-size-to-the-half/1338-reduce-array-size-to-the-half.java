class Solution {
    public int minSetSize(int[] arr) {
        int half = 0;
        HashMap<Integer,Integer> map = new HashMap<>();
        
        for(int num : arr){
            map.put(num,map.getOrDefault(num,0)+1);
        }
        List<Integer> list = new ArrayList<>(map.values());
        Collections.sort(list);
        int i = 0,count=0;
        while(half < arr.length/2){
            half+=list.get(list.size()-i-1);
            i++;
            count++;
        }
        return count;
    }
}