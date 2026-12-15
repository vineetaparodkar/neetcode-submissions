class Solution {
    public void islandsAndTreasure(int[][] grid) {
        int[] dx = {0,0,-1,1};
        int[] dy = {-1,1,0,0};
        int m = grid.length;
        int n = grid[0].length;
         Queue<int[]> queue = new ArrayDeque<>();
         for(int i = 0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]==0){
                    queue.offer(new int[]{i,j});
                }
            }
        }

        while(!queue.isEmpty()){
            int waveSize = queue.size();
            while(waveSize>0){
                int[] curr = queue.poll();
                int i = curr[0];
                int j = curr[1];
                for(int k =0;k<4;k++){
                    int row = i + dx[k];
                    int col = j + dy[k];
                    if(row>=0 && row<m && col>=0 && col<n && grid[row][col]==Integer.MAX_VALUE){
                        queue.offer(new int[]{row,col});
                        grid[row][col]=grid[i][j]+1;
                    }
                }
                waveSize--;
            }
        }
    }
}
