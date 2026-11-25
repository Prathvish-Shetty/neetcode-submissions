class Solution {
    public void islandsAndTreasure(int[][] grid) {
        Queue<int[]> q = new ArrayDeque<>(); // i,j,dist
        int m = grid.length, n = grid[0].length;
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if(grid[i][j] == 0){
                    q.offer(new int[]{i, j, 0});
                }
            }
        }
        while(!q.isEmpty()){
            int[] front = q.poll();
            int i = front[0], j = front[1], dist = front[2];
            int[][] dirs = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
            for(int[] dir : dirs){
                int ni = i+dir[0], nj = j+dir[1];
                if(ni >= 0 && ni < m && nj >= 0 && nj < n && grid[ni][nj] != -1){
                    if(grid[ni][nj] > grid[i][j]+1){
                        grid[ni][nj] = grid[i][j]+1;
                        q.offer(new int[]{ni, nj, grid[ni][nj]});
                    }
                }
            }
        }
    }
}
