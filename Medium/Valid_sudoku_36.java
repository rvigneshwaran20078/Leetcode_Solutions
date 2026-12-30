class Valid_sudoku_36{
    private static  boolean issafe(char[][] board,int row,int col,char digit){

         //Validate Row
         for(int c=0;c<9;c++){
            if(c!=col && board[row][c]==digit){
                return false;
            }
         }
        //Validate column
        for(int r=0;r<9;r++){
            if(r!=row && board[r][col]==digit){
                return false;
            }
        }
        
        //Validate submatrix
        int sm_row=row-row%3;
        int sm_col=col-col%3;
        for(int r=sm_row;r<sm_row+3;r++){
            for(int c=sm_col;c<sm_col+3;c++){
                if(r!=row && c!=col && board[r][c]==digit){
                    return false;
                }
            }
        }
        return true;


    }
    private static boolean validation(char[][] board,int row,int col){
        if(col==9){
            row++;
            col=0;
        }

        //Check if we have reached the end of the board
        if(row==9){
            return true;
        }

        if(board[row][col]=='.'){
            return validation(board,row,col+1);
        }
        else{
            char digit=board[row][col];
            if(issafe(board,row,col,digit)){
                     return validation(board,row,col+1);

            }
          
        
        return false;}
    }
    private static boolean validsudoku(char[][] board){


        //Wrapper funtion
        //Arms length-Validation and trivion

        //Set the environment
        //Recursive
       return  validation(board,0,0);


    }

    public static void main(String[] args){
        //Test casel

        char[][] board1={{'5','3','.','.','7','.','.','.','.'},
                         {'6','.','.','1','9','5','.','.','.'},
                         {'.','9','8','.','.','.','.','6','.'},
                         {'8','.','.','.','6','.','.','.','3'},
                         {'4','.','.','8','.','3','.','.','1'},
                         {'7','.','.','.','2','.','.','.','6'},
                         {'.','6','.','.','.','.','2','8','.'},
                         {'.','.','.','4','1','9','.','.','5'},
                         {'.','.','.','.','8','.','.','7','9'}};
        System.out.println(validsudoku(board1));

        //Test case2
        char[][] board2={{'8','3','.','.','7','.','.','.','.'},
                         {'6','.','.','1','9','5','.','.','.'},
                         {'.','9','8','.','.','.','.','6','.'},
                         {'8','.','.','.','6','.','.','.','3'},
                         {'4','.','.','8','.','3','.','.','1'},
                         {'7','.','.','.','2','.','.','.','6'},
                         {'.','6','.','.','.','.','2','8','.'},
                         {'.','.','.','4','1','9','.','.','5'},
                         {'.','.','.','.','8','.','.','7','9'}};
        System.out.println(validsudoku(board2));

        //Test case3

        char[][] board3={{'5','3','.','.','7','.','.','.','.'},
                         {'6','.','.','1','9','5','.','.','.'},
                         {'.','9','8','.','.','.','.','6','.'},
                         {'8','.','.','.','6','.','.','.','3'},
                         {'4','.','.','8','.','3','.','.','1'},
                         {'7','.','.','.','2','.','.','.','6'},
                         {'.','6','.','.','.','.','2','8','.'},
                         {'.','.','.','4','1','9','.','.','5'},
                         {'.','.','.','.','8','.','9','7','9'}};
        System.out.println(validsudoku(board3));

    }
}

//Solved date:30/12/26
//This problem is solved using backtracking and recursion. 
// The issafe function checks if the current digit can be placed in the given row and column without violating Sudoku rules. 
// The validation function recursively checks each cell in the board, moving to the next cell if the current one is valid. 
// If all cells are valid, it returns true; otherwise, it returns false.

//Problem link:https://leetcode.com/problems/valid-sudoku/