class Solution {
    public void setZeroes(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        boolean fr=false;
        boolean fc=false;
        for (int i=0;i<m;i++){
            if(grid[i][0]==0)fr=true;
        }
        for(int j=0;j<n;j++){
            if(grid[0][j]==0)fc=true;
        }
        for(int i=1;i<m;i++){
            for(int j=1;j<n;j++){
                if(grid[i][j]==0){
                    grid[i][0]=0;
                    grid[0][j]=0;
                }
            }
        }
        for(int i=1;i<m;i++){
            for(int j=1;j<n;j++){
                if(grid[i][0]==0 || grid[0][j]==0){
                    grid[i][j]=0;
                }
            }
        }
        if(fr){
            for(int i=0;i<m;i++){
                grid[i][0]=0;
            }
        }
        if(fc){
            for(int j=0;j<n;j++){
                grid[0][j]=0;
            }
        }
    }
}
