public class Sudoku_solver_37{

    private static void print(char[][] board){
        for(int r=0;r<9;r++){
            for(int c=0;c<9;c++){
                System.out.printf("%c  ",board[r][c]);
            }
            System.out.println();
        }
    }

    private static boolean issafe(char[][] board,int row,int col,char digit){

        //Validate row
        for(int c=0;c<9;c++){
            if(board[row][c]==digit){
                return false;
            }
        }
        //validate column

        for(int r=0;r<9;r++){
            if(board[r][col]==digit){
                return false;
            }
        }

        //validate submatrix
        int s_r=(row/3)*3;
        int s_c=(col/3)*3;
        for(int r=0;r<3;r++){
            for(int c=0;c<3;c++){
                if(board[r+s_r][c+s_c]==digit){
                    return false;
                }
            }
        }
      return true;          

    }
    private static boolean sudokufiller(char[][] board,int row,int col){


        //base case
        if(col==9){
            row++;
            col=0;
        }

        //Find problem is solved or not
        if(row==9){
            print(board);
            return true;
        }
        if(board[row][col]=='.'){
            //Enumerate all the choices
            for(char digit='1';digit<='9';digit++){
                if(issafe(board,row,col,digit)){
                    //Do
                    board[row][col]=digit;

                    //Further recursive call
                    if(sudokufiller(board,row,col+1)){
                        return true;
                    }
                    //Undo
                    board[row][col]='.';

                }
            }
        }
        else{
            return sudokufiller(board,row,col+1);
        }
        return false;
    }
    public static void sudoSolver(char[][] board){
        //Wrapper funtion
        //Arms length-validation and trivion

        //Set the environment
        //Recursive fution-call the helper funtion,pass the environment

        sudokufiller(board,0,0);

    }
    public static void main(String[] args){

        //test case 1
        char[][] board={{'5','3','.','.','7','.','.','.','.'},
                        {'6','.','.','1','9','5','.','.','.'},
                        {'.','9','8','.','.','.','.','6','.'},
                        {'8','.','.','.','6','.','.','.','3'},
                        {'4','.','.','8','.','3','.','.','1'},
                        {'7','.','.','.','2','.','.','.','6'},
                        {'.','6','.','.','.','.','2','8','.'},
                        {'.','.','.','4','1','9','.','.','5'},
                        {'.','.','.','.','8','.','.','7','9'}};
        sudoSolver(board);

    }
}


//Solved date:31/12/2026
//Problem:Write a program to solve a Sudoku puzzle by filling the empty cells.

/*A sudoku solution must satisfy all of the following rules:

Each of the digits 1-9 must occur exactly once in each row.
Each of the digits 1-9 must occur exactly once in each column.
Each of the digits 1-9 must occur exactly once in each of the 9 3x3 sub-boxes of the grid.
The '.' character indicates empty cells.*/

Problem link:https://leetcode.com/problems/sudoku-solver/description/