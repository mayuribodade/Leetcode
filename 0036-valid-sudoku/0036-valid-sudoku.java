class Solution {
    public boolean isValidSudoku(char[][] board) {
        boolean[][] row = new boolean[9][9];
        boolean[][] col = new boolean[9][9];
        boolean[][] box = new boolean[9][9];

        for(int i=0 ; i<9 ; i++){
            for(int j=0 ; j<9 ; j++){
                char ch = board[i][j];

                if(ch == '.')continue;

                //now we are giving particular index to each and every row and col
                int num = ch - '1';//1 to 9 becomes 0 to 8 index
                int boxindex = (i/3)*3 + j/3;

                if(row[i][num] || col[j][num] || box[boxindex][num]) return false;

                row[i][num] = true;
                col[j][num] = true;
                box[boxindex][num] = true;
            }
        }
        return true;
    }
}