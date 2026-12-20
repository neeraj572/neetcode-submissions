class Solution {
    public boolean isValidSudoku(char[][] board) {
        Set<String> set = new HashSet<>();
        for(int i=0; i<9; i++){
            for(int j=0; j<9; j++){
                if(board[i][j] =='.') continue;
                int num = board[i][j];
                if(
                    !set.add(num + " row"+ i) ||
                    !set.add(num + " col"+ j) ||
                    !set.add(num + " board"+ i/3+ "-"+ j/3)
                ){
                    return false;
                }
            }
        }
        return true;
    }
}
