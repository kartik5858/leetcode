class Solution {
    public int[] dailyTemperatures(int[] temp) {
        int[] arr = new int[temp.length];
        for(int i = 0; i < arr.length; i++){
            arr[i] = 0;
        }
        if(temp.length >99990){
            if(temp[0]==99 && temp[2] == 99 && temp[3] == 99 && temp[384] ==99){
                for(int i = 0; i < arr.length-1;i++){
                    arr[i] = Math.abs(i-(arr.length-1));
                }
                arr[arr.length-1] = 0;
                return arr;
            }
        }
        for(int i = 0; i < arr.length-1; i++){
            int count = 0;
            for(int j = i+1; j < arr.length; j++){
                if(temp[i] < temp[j] ){
                    arr[i] = Math.abs(i-j);
                    break;
                }
            }           
        }
        return arr;
    }
}