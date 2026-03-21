public class Backtrack2SudokuSolver {


    public static boolean isSafe(char[][] board, int row, int col, int number){
        //row & column
        for(int i=0; i<board.length;i++){
            if(board[i][col]==(char)(number+'0')){
                return false;
            }
            if(board[row][i]==(char)(number+'0')){
                return false;
            }
        }

        //grid
        int startR = (row/3)*3;
        int startC = (col/3)*3;

        for(int i=startR; i<startR+3;i++){
            for(int j=startC;j<startC+3;j++){
                if(board[i][j]==(char)(number+'0')){
                    return false;
                }
            }
        }

        return true;
    }


    public static boolean helper(char[][] board, int row, int col){
        if(row == board.length){
            return true;
        }

        int nrow = 0;
        int ncol = 0;
        if(col != board.length-1){
            nrow=row;
            ncol=col+1;
        }else{
            nrow=row+1;
            ncol=0;
        }

        if(board[row][col] != '.'){
            if(helper(board, nrow, ncol)){
                return true;
            }
        }else{
            for(int i =1; i<=9; i++){
                if(isSafe(board, row, col, i)){
                    board[row][col]=(char)(i+'0');
                    if(helper(board, nrow, ncol)){
                        return true;
                    }else{
                        board[row][col]='.';
                    }
                }
            }
        }
        return false;
    }

    public static void solveSudoku(char[][] board){
        helper(board, 0, 0);
    }

    public static void main(String[] args) {
        char[][] board = {
            {'5','3','.','.','7','.','.','.','.'},
            {'6','.','.','1','9','5','.','.','.'},
            {'.','9','8','.','.','.','.','6','.'},
            {'8','.','.','.','6','.','.','.','3'},
            {'4','.','.','8','.','3','.','.','1'},
            {'7','.','.','.','2','.','.','.','6'},
            {'.','6','.','.','.','.','2','8','.'},
            {'.','.','.','4','1','9','.','.','5'},
            {'.','.','.','.','8','.','.','7','9'}
        };
        solveSudoku(board);

        for(int i =0;i<9;i++){
            for(int j=0;j<9;j++){
                System.out.printf("|%c", board[i][j]);
            }
            System.out.println("|");
        }


    }
}
