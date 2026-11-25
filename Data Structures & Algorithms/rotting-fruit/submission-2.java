class Solution {
    public int orangesRotting(int[][] grid) {
        Queue<int[]> q = new ArrayDeque<>(); 
        int m = grid.length, n = grid[0].length;
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if(grid[i][j] == 2) q.offer(new int[]{i, j});
            }
        }
        int time = 0;
        while(!q.isEmpty()){
            int s = q.size();
            boolean hasFreshOranges = false;
            while(s > 0){
                int[] f = q.poll();
                int i = f[0], j = f[1];
                int[][] dirs = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
                for(int[] dir : dirs){
                    int ni = i+dir[0], nj = j+dir[1];
                    if(ni >= 0 && ni < m && nj >= 0  && nj < n && grid[ni][nj] == 1){
                        hasFreshOranges = true;
                            grid[ni][nj] = 2;
                            q.offer(new int[]{ni, nj});
                    }
                }
                s--;
            }
            if(hasFreshOranges) time++;
        }
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if(grid[i][j] == 1) return -1;
            }
        }
        return time;
    }
}
