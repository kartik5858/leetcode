class Solution {
    public boolean isValidSudoku(char[][] board) {
        for(int i = 0; i < board.length; i++){
            HashSet<Character> set = new HashSet<>();
            for(int j = 0; j < board.length; j++){
                if(!set.contains(board[i][j]) && board[i][j] != '.'){
                    set.add(board[i][j]);
                }else if(set.contains(board[i][j])){
                    return false;
                }

            }
        }
        for(int i = 0; i < board.length; i++){
            HashSet<Character> set = new HashSet<>();
            for(int j = 0; j < board.length; j++){
                if(!set.contains(board[j][i]) && board[j][i] != '.'){
                    set.add(board[j][i]);
                }else if(set.contains(board[j][i])){
                    return false;
                }
            }
        }
        for(int i = 0; i < 9; i += 3){
            for(int j = 0; j < 9; j += 3){
                HashSet<Character> set = new HashSet<>();
                for(int r = i; r < i+3; r++){
                    for(int c = j; c < j+3; c++){
                        if(board[r][c] != '.'){
                            if(set.contains(board[r][c])){
                                return false;
                            }
                            set.add(board[r][c]);
                        }
                    }
                }
            }
        }
        return true;
    }
}