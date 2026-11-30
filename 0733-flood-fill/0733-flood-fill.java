class Solution {
    private void dfs(int r,int c,int[][] img , int[][]arr ,int or,int cr){
        
        arr[r][c] = cr ;
        int[] delRow = {-1,0,1,0};
        int[] delCol = {0,1,0,-1};
        for(int k=0;k<4;k++){
            int nr = r+delRow[k];
            int nc = c+delCol[k];
            if(nr>=0 && nr<img.length && nc>=0 && nc <img[0].length && img[nr][nc] == or && arr[nr][nc] == or){
                
                dfs(nr,nc,img,arr,or,cr);
            }
        }
    }
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int m = image.length;
        int n = image[0].length;
        int arr[][] = new int[m][n];
        for(int i =0;i<m;i++){
            for(int j =0;j<n;j++){
                arr[i][j] = image[i][j];
            }
        }
        int or = image[sr][sc];
        if(or == color) return image;
        dfs(sr,sc,image,arr,or,color);
        return arr;
    }
}