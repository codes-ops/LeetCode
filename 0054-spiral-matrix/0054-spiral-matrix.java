class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;

        boolean[][] visited = new boolean[m][n];
        List<Integer> ans = new ArrayList<>();
        int row = 0;
        int col = 0;
        int[] dr = {0, 1, 0, -1};
        int[] dc = {1, 0, -1, 0};
        int direction = 0;
        for (int i = 0; i < m * n; i++) {
            ans.add(matrix[row][col]);
            visited[row][col] = true;
            int newRow = row + dr[direction];
            int newCol = col + dc[direction];
            if (newRow < 0 || newRow >= m ||
                newCol < 0 || newCol >= n ||
                visited[newRow][newCol]) {
                direction = (direction + 1) % 4;
                newRow = row + dr[direction];
                newCol = col + dc[direction];
            }
            row = newRow;
            col = newCol;
        }
        return ans;
    }
}



