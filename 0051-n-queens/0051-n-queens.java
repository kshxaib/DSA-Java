class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> ans = new ArrayList<>();
        char board[][] = new char[n][n];

        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                board[i][j] = '.';
            }
        }

        findNQueens(ans, board, n, 0);
        return ans;
    }

    public void findNQueens(List<List<String>> ans, char board[][], int n, int row){
        if(row == n){
            List<String> temp = new ArrayList<>();
            for(int i=0; i<n; i++){
                temp.add(new String(board[i]));
            }

            ans.add(temp);
            return;
        }

        for(int col=0; col<n; col++){
            if(isSafe(board, row, col)){
                board[row][col] = 'Q';
                findNQueens(ans, board, n, row +1);
                board[row][col] = '.';
            }
        }
    }

    public boolean isSafe(char board[][], int row, int col){
        for(int i=0; i<row; i++){
            if(board[i][col] == 'Q') return false;
        }

        for (int i = row, j = col; i >= 0 && j >= 0; i--, j--) { 
            if (board[i][j] == 'Q') return false;
        }

        for (int i = row, j = col; i >= 0 && j < board[0].length; i--, j++) { 
            if (board[i][j] == 'Q') return false;
        }

        return true;
    }
}