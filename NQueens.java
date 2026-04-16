public class NQueens {

    static int N = 4; // Change N for different sizes

    // Function to print solution
    static void printSolution(int board[][]) {
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    // Check if safe to place queen
    static boolean isSafe(int board[][], int row, int col) {

        // Check left side row
        for (int i = 0; i < col; i++)
            if (board[row][i] == 1)
                return false;

        // Check upper diagonal
        for (int i = row, j = col; i >= 0 && j >= 0; i--, j--)
            if (board[i][j] == 1)
                return false;

        // Check lower diagonal
        for (int i = row, j = col; i < N && j >= 0; i++, j--)
            if (board[i][j] == 1)
                return false;

        return true;
    }

    // Recursive function (Backtracking)
    static boolean solveNQ(int board[][], int col) {

        // Base case: all queens placed
        if (col >= N)
            return true;

        // Try placing queen in all rows
        for (int i = 0; i < N; i++) {

            if (isSafe(board, i, col)) {

                board[i][col] = 1; // place queen

                // Recur for next column
                if (solveNQ(board, col + 1))
                    return true;

                // Backtrack
                board[i][col] = 0;
            }
        }

        return false;
    }

    public static void main(String[] args) {

        int board[][] = new int[N][N];

        if (!solveNQ(board, 0)) {
            System.out.println("No Solution exists");
        } else {
            printSolution(board);
        }
    }
}
