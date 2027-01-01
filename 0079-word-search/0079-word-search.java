class Solution {
    boolean dfs(int x, int y, int i, char[][] board,boolean[][] vis, String word) {

        int n = board.length;
        int m = board[0].length;
        if(x < 0 || x >= n || y < 0 || y >= m || vis[x][y]){
            return false;
        }

        if(board[x][y] != word.charAt(i)){
            return false;
        }

        if(i == word.length() - 1){
            return true;
        }
        vis[x][y] = true;

        boolean a = dfs(x, y-1, i+1, board, vis, word);
        boolean b = dfs(x, y+1, i+1, board, vis, word);
        boolean c = dfs(x+1, y, i+1, board, vis, word);
        boolean d = dfs(x-1, y, i+1, board, vis, word);
        boolean found = a || b || c || d;
        vis[x][y] = false;
        return found;
    }
    public boolean exist(char[][] board, String word) {

        int n = board.length;
        int m = board[0].length;

        boolean[][] vis = new boolean[n][m];

        for(int x = 0; x < n; x++){
            for(int y = 0; y < m; y++){

                if(dfs(x, y, 0, board, vis, word)){
                    return true;
                }
            }
        }

        return false;
    }
}

