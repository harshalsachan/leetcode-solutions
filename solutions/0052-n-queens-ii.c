

int isSafe(int **board , int n , int r , int c) {
    //just logic 
    //row
    for(int i =0 ; i<n; i++) {
        if(board[r][i] == 1)  return 0;    
    }
    //col
    for(int i =0 ; i<n; i++) {
        if(board[i][c] == 1)  return 0;  
    }
    //diagonalleft
    for(int i = 0 ; r-i>=0 && c+i<n ; i++) {
        if(board[r-i][c+i] == 1) return 0;
    } 
    for(int i = 0 ; c-i>=0 && r+i<n ; i++) {
        if(board[r+i][c-i] == 1) return 0;
    } 
    //diagonalright
    for(int i = 0 ; r-i>=0 && c-i>=0 ; i++) {
        if(board[r-i][c-i] == 1) return 0;
    } 
    for(int i = 0 ; r+i<n && c+i<n ; i++) {
        if(board[r+i][c+i] == 1) return 0;
    } 
    return 1;
}

int totalQueen(int **board , int n , int r , int c , int qleft) {
    if(qleft == 0) {
        return 1;
    }
    if(r == n) return 0;
    if(c == n) return totalQueen(board,n,r+1,0,qleft);
    int ways = 0;
    if(isSafe(board,n,r,c)) {
        board[r][c] = 1;
        ways += totalQueen(board,n,r+1,0,qleft-1);
        board[r][c] = 0;
    }
    ways += totalQueen(board,n,r,c+1,qleft);
    return ways;
}

int totalNQueens(int n) {
 // i hope so this time i can do it  
 // we got the n we need to do the **** part 
 int **board;
 board = (int**)malloc(n*sizeof(int*));
 for(int i = 0 ; i < n ; i++) 
 {
    board[i] = (int*)calloc(n , sizeof(int));
 }

 return totalQueen(board,n,0,0,n);
}
