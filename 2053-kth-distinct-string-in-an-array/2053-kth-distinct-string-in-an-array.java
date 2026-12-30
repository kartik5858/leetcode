class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashSet<String> set = new HashSet<>();
        HashSet<String> set2 = new HashSet<>();
        List<String> list = new ArrayList<>();
        int h=0;
        String m="";
        for(int i = 0 ; i < arr.length; i++){
            if(set.add(arr[i]))
                list.add(arr[i]);

            else
                set2.add(arr[i]);
            
        }
        if(set.size() - set2.size() < k){
            return "";
        }
        for(String s : list){
            if(!set2.contains(s)){
                h++;
                if(h==k){
                    m = s;
                    break;
                }
            }
        }
        return m;
    }
}