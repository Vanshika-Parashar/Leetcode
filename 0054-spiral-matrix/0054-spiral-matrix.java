class Solution {
    public List<Integer> spiralOrder(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        int sr=0;
        int sc=0;
        int er=m-1;
        int ec=n-1;
        int i=0;
        int j=0;
        List<Integer>list=new ArrayList<>();
        while(sr<=er && sc <=ec){
            i=sr;
            j=sc;
            while(j<=ec){
                list.add(grid[i][j]);
                j++;
            }
            sr++;
            i=sr;
            j=ec;
            while(i<=er){
                list.add(grid[i][j]);
                i++;
            }
            ec--;
            if(sr<=er){
                j=ec;
                i=er;
                while(j>=sc){
                    list.add(grid[i][j]);
                    j--;
                }
                er--;
            }
            if(sc<=ec){
                i=er;
                j=sc;
                while(i>=sr){
                    list.add(grid[i][j]);
                    i--;
                }
            }
            sc++;

        }
        return list;
        
    }
}