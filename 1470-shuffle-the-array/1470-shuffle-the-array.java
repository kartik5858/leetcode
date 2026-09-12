class Solution {
    public int[] shuffle(int[] arr, int n) {
        ArrayList<Integer> list = new ArrayList<>();
        ArrayList<Integer> list2 = new ArrayList<>();
        for(int i = 0; i < n; i++){
            list.add(arr[i]);
        }
        for(int i = n; i < arr.length; i++){
            list2.add(arr[i]);
        }
        for(int i = 0,j=0,k=0; i < arr.length && j < n && k < n; i++){
                if(i%2==0){
                    arr[i] = list.get(j);
                    j++;
                }
                if(i%2 ==1){
                    arr[i] = list2.get(k);
                    k++;
                }
        }
        return arr;
    }
}