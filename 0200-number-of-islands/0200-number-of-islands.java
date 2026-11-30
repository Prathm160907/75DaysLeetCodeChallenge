class Pair {
    public int first;
    public int second;

    Pair(int first, int second) {
        this.first = first;
        this.second = second;
    }
}
class Solution {
    private void bfs(int i,int j,char[][] grid , int[][] arr){
        Queue <Pair> q = new LinkedList<Pair>();
        arr[i][j]=1;
        q.add(new Pair(i, j));

        while(!q.isEmpty()){
            int r = q.peek().first;
            int c = q.peek().second;
            q.remove();
            int[] delRow = {-1, 0, 1, 0};
            int[] delCol = {0, 1, 0, -1};

            for(int k = 0; k < 4; k++) {
                int nr = r + delRow[k];
                int nc = c + delCol[k];

                if(nr >= 0 && nr < arr.length &&
                nc >= 0 && nc < arr[0].length &&
                grid[nr][nc] == '1' && arr[nr][nc] == 0) {

                    arr[nr][nc] = 1;
                    q.add(new Pair(nr, nc));
                }
            }
        }


    }
    public int numIslands(char[][] grid) {
        int[][] arr = new int [grid.length][grid[0].length];
        int is =0;
        for(int i=0;i<grid.length;i++){
            for(int j =0;j<grid[0].length;j++){
                if(grid[i][j]=='1' && arr[i][j]==0){
                    is++;
                    bfs(i,j,grid,arr);
                }
            }
        }
        return is;
    }
}