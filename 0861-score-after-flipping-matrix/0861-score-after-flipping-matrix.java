class Solution {
    public int matrixScore(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        //flip row where first element is 0;
        for(int i=0;i<m;i++){
            if(grid[i][0]==0)
            for(int j=0;j<n;j++){
               if(grid[i][j]==0){
                grid[i][j]=1;
               }else{
                grid[i][j]=0;
               }
            }
        }
        //step2:check every column and flip where no of zero is less than no of ones
        
        for(int j=0;j<n;j++){
            int no=0;
            int nz=0;
            for(int i=0;i<m;i++){
                if(grid[i][j]==0){
                    nz++;
                }else{
                    no++;
                }
            }
            if(nz>no){
                for(int i=0;i<m;i++){
                    if(grid[i][j]==0){
                        grid[i][j]=1;
                    }else{
                        grid[i][j]=0;
                    }
                }
            }
        }
        //calculate score by converting binary to decimal;
        int score=0;
        int x=1;
        for(int j=n-1;j>=0;j--){
            for(int i=0;i<m;i++){
                score+=(grid[i][j]*x);
            }
            x*=2;
        }
        return score;
        
    }
}