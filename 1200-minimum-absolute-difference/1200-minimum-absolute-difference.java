class Solution {
    public List<List<Integer>> minimumAbsDifference(int[] arr) {
        int min = Integer.MAX_VALUE;
        List<List<Integer>> list = new ArrayList<>();
        //HashSet<List<Integer>> set = new HashSet<>();
        Arrays.sort(arr);
        for(int i = 1; i < arr.length; i++){
            min = Math.min(min, arr[i] - arr[i-1]);
        }
       
        for(int i = 1; i < arr.length; i++){
            
            
                if(Math.abs(arr[i]-arr[i-1]) == min){
                    List<Integer> list2 = new ArrayList<>();
                    list2.add(arr[i-1]);
                    list2.add(arr[i]);
                    list.add(list2);
                }
           
        }
        return list;
    }
}