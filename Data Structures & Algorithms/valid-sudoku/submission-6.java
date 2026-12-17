class Solution {
    public boolean isValidSudoku(char[][] board) {
        for(int j = 0; j < board.length; j++){
            HashSet<Character> seen = new HashSet<>();
            for(int k = 0; k < board.length; k++){
                if(board[j][k] == '.') continue;
                if(seen.contains(board[j][k])) return false;
                seen.add(board[j][k]);
            }
        }
        for(int j = 0; j < board.length; j++){
            HashSet<Character> seen = new HashSet<>();
            for(int k = 0; k < board.length; k++){
                if(board[k][j] == '.') continue;
                if(seen.contains(board[k][j])) return false;
                seen.add(board[k][j]);
            }
        }
        for(int j = 0; j < board.length; j+=3){
            for(int k = 0; k < board.length; k+=3){
                if (helper(board, j, k) == false) return false;
            }
        }

        return true;
    }

    public boolean helper(char[][] board, int jstart, int kstart){
        HashSet<Character> seen = new HashSet<>();
        for(int j = jstart; j < jstart+3; j++){
            for(int k = kstart; k < kstart+3; k++){
                if(board[j][k] == '.') continue;
                if(seen.contains(board[j][k])) return false;
                seen.add(board[j][k]);
            }
        }
        return true;
    }

}
