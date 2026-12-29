import java.util.*;

public class N_Queen_51 {
    private static List<String> print(int[] qpos, int n) {
        List<String> board = new ArrayList<>(n);
        for (int row = 0; row < n; row++) {
            char[] line = new char[n];
            Arrays.fill(line, '.');
            line[qpos[row]] = 'Q';
            board.add(new String(line));
        }
        return board;

    }

    private static boolean issafe(int[] qpos,int cur_row,int col,int n){
        //Leftdiagonal

        for(int left_r=cur_row-1, left_c=col-1; left_r>=0 && left_c>=0;left_r--,left_c--){
            if(qpos[left_r]==left_c){
                return false;
            }
        }
        //Up

        for(int u_r=cur_row-1; u_r>=0 ;u_r--){
            if(qpos[u_r]==col){
                return false;
            }
        }
        //RightDiagonal

        for(int right_r=cur_row-1,right_c=col+1; right_r>=0 && right_c<n;right_r--,right_c++){
            if(qpos[right_r]==right_c){
                return false;
            }
        }
        return true;



    }

    private static void Nqueensolve(int[] qpos, int n, int cur_row, List<List<String>> ans) {
        //Check problem is solved

        if (n == cur_row) {
            ans.add(print(qpos, n));
        }
        //Enumerate all possible choices

        for (int col = 0; col < n; col++) {

            if (issafe(qpos, cur_row, col,n)) {
                //Do
                qpos[cur_row] = col;
                //Further recursive
                Nqueensolve(qpos, n, cur_row + 1,ans);
                //undo
                qpos[cur_row] = -1;
            }

        }

    }

    public static List<List<String>> solveNQueens(int n) {
        List<List<String>> ans = new ArrayList<>();

        //Wrapper funtion
        //Arms length-validation and trivion
        if (n <= 0) {
            return ans;
        }
        

        //Set  the environment

        int[] qpos = new int[n];
        Arrays.fill(qpos, -1);

        //call the recurvise funtion

        Nqueensolve(qpos, n, 0, ans);
        return ans;

    }
    public static void main(String[] args) {
       
        int n = 8;
        List<List<String>> ans = solveNQueens(n);
        for (List<String> board : ans) {
            for (String row : board) {
                System.out.println(row);
            }
            System.out.println();
        }
    }
}


//Solved date:29/12/2026
//Problem link:https://leetcode.com/problems/n-queens/description/
//This code implements a solution to the N-Queens problem using backtracking. 
// The `solveNQueens` method initializes the board and starts the recursive solving process. 
// The `Nqueensolve` method attempts to place queens row by row, checking for safety using the `issafe` method. If a valid configuration is found, it is added to the list of solutions.
//  The `print` method formats the board for output.


//This is first problem i solved in leetcode hard section and this is way to understand the backtracking algorithm.
