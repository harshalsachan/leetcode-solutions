int isSafe(char **board , int n , int r , int c , char num) {
    //row
    for(int i = 0 ; i < n ; i++) {
        if(board[r][i] == num) return 0;
    }
    //col
    for(int i = 0 ; i < n ; i++) {
        if(board[i][c] == num) return 0;
    }
    //block
    int startRow = r - r %3;
    int startCol = c - c %3;
    for(int i = startRow ; i < startRow +3 ; i++) {
        for(int j = startCol ; j < startCol+3 ; j++) {
            if(board[i][j] == num) 
            return 0;
        }
    }
    return 1;
}

int solve (char **board , int n , int r, int c) {
    if( r == n-1 && c == n) {
        return 1;// finally found return whole
    }
    if(c == n) {
        return solve(board,n,r+1,0);
    }
    if(board[r][c] != '.') {
       return solve(board,n,r,c+1);   
    }

    for(char i = '1' ; i <= '9' ; i++) {
       if( isSafe(board,n ,r,c,i)) {
        board[r][c] = i;
       if( solve(board,n,r,c+1)) {
        return 1;
       }
      board[r][c] = '.';
       }
    }
    return 0;
}
void solveSudoku(char** board, int boardSize, int* boardColSize) {
    solve(board,9,0,0);    
}
