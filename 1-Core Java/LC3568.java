import java.util.Arrays;

class Solution {
    public int minMoves(String[] classroom, int energy) {
        int m = classroom.length;
        int n = classroom[0].length();

        int grid[][] = new int[m][n];
        int i = 0, lcount =0, rmove = energy; 
        int []start = new int [2];
        for(String s : classroom){
            int  j = 0;
            for(char ch : s.toCharArray()){
                if(ch == 'S'){
                    start[0] = i;
                    start[1] = j;
                } 
                if(ch == 'L') lcount++;
                grid[i][j] = ch;
                j++;
            }
            i++;
        }

        for (int[] arr : grid) {
            for (int k : arr) {
                System.out.print((char)k + " ");
            }
            System.out.println();
        }

        return getMove(grid, m, n, energy, lcount, rmove, 0, start, 0); // Placeholder return statement   
    }

    public int getMove(int grid[][], int m, int n, int energy,  int lcount, int rmove, int lfound,  int [] start, int move){
        move++;
        if(rmove == 0 && lfound != lcount) return -1;

        if(grid[start[0]][start[1]] == 'L'){
            lfound++;
            grid[start[0]][start[1]] = 0;
        }

        if(lfound == lcount) return move;

        if(grid[start[0]][start[1]] == 'R') rmove = energy;


        int result[] = new int[4];
        //up
        if(start[1]>0 && grid[start[0]][start[1] - 1]!='R'){
            --start[1];
           result[0] =  getMove(grid, m, n, energy, lcount, rmove, lfound, start, move);
        }

        //down
        if(start[1]<n && grid[start[0]][1 + start[1]]!='R'){
            ++start[1];
           result[1] =  getMove(grid, m, n, energy, lcount, rmove, lfound, start, move);
        }

        //left
        if(start[0]>0 && grid[start[0] - 1 ][start[1]]!='R'){
            --start[1];
          result[2] =  getMove(grid, m, n, energy, lcount, rmove, lfound, start, move);
        }
        if(start[1]<m && grid[1 + start[0]][start[1]]!='R'){
            ++start[1];
           result[3] =  getMove(grid, m, n, energy, lcount, rmove, lfound, start, move);
        }

        int minValue = Integer.MAX_VALUE;
        for(int i = 0; i<4; i++){
            if(result[i] != -1){
                if(result[i]<minValue){
                    minValue = result[i];
                }
            }
        }

        return minValue;
    }
}

public class LC3568{
    public static void main(String[] args) {
        Solution s = new Solution();
        s.minMoves(new String[] {"L.S", "RXL"}, 2);
    }
} 