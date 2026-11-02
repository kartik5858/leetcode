class Solution {
    public String reverseVowels(String s) {
        List<Character> list = new ArrayList<>();
        List<Integer> list1 = new ArrayList<>();
        char[] arr = s.toCharArray();
        for(int i = 0; i < arr.length; i++){
            if(arr[i] == 'a' || arr[i] == 'e' || arr[i] == 'i' || arr[i] == 'o' || arr[i] == 'u' || arr[i] == 'A' || arr[i] == 'E' || arr[i] == 'I' || arr[i] == 'O' || arr[i] == 'U'){
                list.add(arr[i]);
                list1.add(i);
            }
        }
        int j = 0;
        for(int i = 0 ; i < arr.length; i++){
            if(j < list1.size() && list1.get(j) == i){
                arr[i] = list.get(list.size()-j-1);
                j++;
            }  
        }
       // System.out.print(list1.get(1));
        String str = new String(arr);
        return str;
    }
}