/**
 * Return an array of arrays of size *returnSize.
 * The sizes of the arrays are returned as *returnColumnSizes array.
 * Note: Both returned array and *columnSizes array must be malloced, assume caller calls free().
 */
 int isSafe(char **board , int n , int r , int c) {
    //just logic 
    //row
    for(int i =0 ; i<n; i++) {
        if(board[r][i] == 'Q')  return 0;    
    }
    //col
    for(int i =0 ; i<n; i++) {
        if(board[i][c] == 'Q')  return 0;  
    }
    //diagonalleft
    for(int i = 0 ; r-i>=0 && c+i<n ; i++) {
        if(board[r-i][c+i] == 'Q') return 0;
    } 
    for(int i = 0 ; c-i>=0 && r+i<n ; i++) {
        if(board[r+i][c-i] == 'Q') return 0;
    } 
    //diagonalright
    for(int i = 0 ; r-i>=0 && c-i>=0 ; i++) {
        if(board[r-i][c-i] == 'Q') return 0;
    } 
    for(int i = 0 ; r+i<n && c+i<n ; i++) {
        if(board[r+i][c+i] == 'Q') return 0;
    } 
    return 1;
}

void totalQueen(char **board , int n , int r , char ***res , int *returnSize) {
    
    if(r == n) {
        //board is complete -> feed the board in res
        char **resboard = (char**)malloc(n*sizeof(char*));
        for(int i = 0 ; i < n ; i++) {
            resboard[i] = (char*)malloc((n+1)*sizeof(char));
            strcpy(resboard[i],board[i]);
        }
        res[*returnSize] = resboard;
        (*returnSize)++;
        return ;
    }

    for(int c = 0 ; c < n; c++) {
        if(isSafe(board,n,r,c)) {
        board[r][c] = 'Q';
        totalQueen(board,n,r+1,res,returnSize);
        board[r][c] = '.';
        }
    }
    return ;
}


char*** solveNQueens(int n, int* returnSize, int** returnColumnSizes) {
    //basically a 3D array 
    // array consisting of 2D arrays

    //2d board memory allocation
    char** board = (char**)malloc(n*sizeof(char*));
    for(int i = 0 ; i < n ; i++) {
        //memory allocation for each 1d array inside 2d array
        board[i] = (char*)malloc((n+1)*sizeof(char));
        for(int j = 0; j < n; j++) {
            board[i][j] = '.';
        }
        board[i][n] = '\0';
    }
    
    //allocate 3d result array
    char*** res = (char***)malloc(500*sizeof(char**)); 

    //intialize the size counter to return
    *returnSize = 0;

    //calculate total queen
    totalQueen(board,n,0,res,returnSize);

    //allocating each column size = n 
    *returnColumnSizes = (int*)malloc((*returnSize) * sizeof(int));
    for(int i = 0 ; i < *returnSize ;i++) {
        (*returnColumnSizes)[i] = n;
    }
    for (int i = 0; i < n; i++) {
        free(board[i]);
    }
    free(board);

    return res;
}
