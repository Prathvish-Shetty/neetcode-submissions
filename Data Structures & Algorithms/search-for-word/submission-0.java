class Solution {
    int[][] dirs = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
    private boolean dfs(char[][] board, String word, int i, int j, int idx){
        if(idx == word.length()) return true;
        if(i < 0 || i == board.length || j < 0 || j == board[0].length || board[i][j] != word.charAt(idx)) return false;
        char c = board[i][j];
        board[i][j] = '#';
        for(int[] dir : dirs){
            if(dfs(board, word, i+dir[0], j+dir[1], idx+1)){
                board[i][j] = c;
                return true;
            }
        }
        board[i][j] = c;
        return false;
    }
    public boolean exist(char[][] board, String word) {
        int m = board.length, n = board[0].length;
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if(dfs(board, word, i, j, 0)) return true;
            }
        }
        return false;
    }
}
