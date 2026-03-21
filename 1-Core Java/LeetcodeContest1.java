public class LeetcodeContest1 {
    public static void main(String[] args) {
        int grid[][] = { { 1, 7, 3 }, { 9, 8, 2 }, { 4, 5, 6 } };
        int n = grid.length, i = 0, j = 0;
        if (grid[i][j] >= 0) {
            for (i = 0; i < n - 1; i++) {
                for (j = 0; j < n - 1; j++) {
                    if (j <= i) {
                        if (grid[i][j] < grid[i + 1][j + 1]) {
                            int temp = grid[i][j];
                            grid[i][j] = grid[i + 1][j + 1];
                            grid[i + 1][j + 1] = temp;
                        }
                    }

                    if (j > i) {
                        if (grid[i][j] > grid[i + 1][j + 1]) {
                            int temp = grid[i][j];
                            grid[i][j] = grid[i + 1][j + 1];
                            grid[i + 1][j + 1] = temp;
                        }
                    }
                    if (grid[i][j] < 0) {
                        for (i = 0; i < n - 1; i++) {
                            for (j = 0; j < n - 1; j++) {
                                if (j <= i) {
                                    if (grid[i][j] > grid[i + 1][j + 1]) {
                                        int temp = grid[i][j];
                                        grid[i][j] = grid[i + 1][j + 1];
                                        grid[i + 1][j + 1] = temp;
                                    }
                                }
                                if (j > i) {
                                    if (grid[i][j] > grid[i + 1][j + 1]) {
                                        int temp = grid[i][j];
                                        grid[i][j] = grid[i + 1][j + 1];
                                        grid[i + 1][j + 1] = temp;
                                    }

                                }

                            }
                        }
                    }
                }
                for (i = 0; i < n; i++) {
                    for (j = 0; j < n; j++) {
                        System.out.print(grid[i][j] + " ");
                    }
                    System.out.println();
                }
            }
        }
    }
}