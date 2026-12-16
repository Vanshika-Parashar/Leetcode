class Solution {
    public void rotate(int[][] grid) {
        //Transpose
        int m=grid.length;
        int n=grid[0].length;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(i<=j){
                    int temp=grid[i][j];
                    grid[i][j]=grid[j][i];
                    grid[j][i]=temp;
                }
            }
        }
        //rotate each row;
        for(int i=0;i<m;i++){
            int st=0;
            int end=n-1;
            while(st<=end){
                int temp=grid[i][st];
                grid[i][st]=grid[i][end];
                grid[i][end]=temp;
                st++;
                end--;
            }
        }
        
    }
}