class Solution {
    public boolean checkValid(int[][] board) {
        for(int i = 0; i < board.length; i++){
            HashSet<Integer> set = new HashSet<>();
            for(int j = 0; j < board.length; j++){
                if(!set.contains(board[i][j])){
                    set.add(board[i][j]);
                }else {
                    return false;
                }

            }
        }
        for(int i = 0; i < board.length; i++){
            HashSet<Integer> set = new HashSet<>();
            for(int j = 0; j < board.length; j++){
                if(!set.contains(board[j][i])){
                    set.add(board[j][i]);
                }else {
                    return false;
                }
            }
        }
        return true;
    }
}